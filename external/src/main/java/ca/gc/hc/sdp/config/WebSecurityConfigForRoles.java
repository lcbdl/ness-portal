package ca.gc.hc.sdp.config;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ca.gc.hc.pathfinder.config.WebSecurityConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.Http403ForbiddenEntryPoint;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.security.web.authentication.preauth.RequestHeaderAuthenticationFilter;
import org.springframework.web.filter.GenericFilterBean;
import ca.gc.hc.pathfinder.service.model.GenericServiceModel;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.CustomUserDetailsService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Configuration
@Order(10)
@Profile("!noGateway")
public class WebSecurityConfigForRoles extends WebSecurityConfig {

	private static final Logger log = LoggerFactory.getLogger(WebSecurityConfigForRoles.class);
	@Autowired
	private Environment env;

	@Value("${operation.logoutURL:./SGLogout}")
	protected String securityGatewayLogoutUrl;

	private static final String[] ignoredResources = new String[]{"/resources/**", "/css/**", "/SGLogout",
			"/SGClearCookies", "/SGLoginSubmit", "/accessDenied", "/js/**", "/SGLogin", "/accessDenied",
			// "/",
			"**.js"};
	@Autowired
	CustomUserDetailsService userDetailsService;

	@Autowired
	UserProfileBusinessService userProfileBusinessService;

	@Override
	public void configure(WebSecurity web) {
		web.ignoring().antMatchers(ignoredResources);
	}

	@Override
	protected void configure(final HttpSecurity http) throws Exception {
		// super.configure(http);
		http.authorizeRequests().antMatchers(new String[]{"/resources/**"}).permitAll()
				.antMatchers(new String[]{"/SGLogin"}).permitAll().antMatchers(new String[]{"/SGLogout"}).permitAll()
				.antMatchers(new String[]{"/SGClearCookies"}).permitAll().antMatchers(new String[]{"/SGLoginSubmit"})
				.permitAll();
		http.exceptionHandling().authenticationEntryPoint(new Http403ForbiddenEntryPoint())
				.accessDeniedPage("/accessDenied").and().authorizeRequests().antMatchers(new String[]{"/SGLogin"})
				.permitAll().and().addFilter(this.requestHeaderAuthenticationFilter((String) null, (String) null));
		// http.authorizeRequests().anyRequest().authenticated().and().formLogin().loginPage("/SGLogin").permitAll().failureForwardUrl("https://www.google.com").and().logout().logoutUrl("/SGLogout").logoutSuccessUrl(securityGatewayLogoutUrl).permitAll();
		http.authorizeRequests().anyRequest().authenticated().and().formLogin().loginPage("/SGLogin").permitAll()
				.failureForwardUrl("https://www.google.com").and().logout().logoutUrl("/logout")
				.addLogoutHandler(new LogoutHandler() {
					@Override
					public void logout(HttpServletRequest request, HttpServletResponse response,
							Authentication authentication) {
						log.debug("call logout handler");
					}
				}).logoutSuccessHandler(new LogoutSuccessHandler() {
					@Override
					public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response,
							Authentication authentication) throws IOException, ServletException {

						log.debug("call logoutSuccessHandler");
						response.sendRedirect(securityGatewayLogoutUrl);
					}
				}).permitAll();

		String cspString = this.env.getProperty("pathfinder.contentSecurityPolicy");
		http.headers().contentSecurityPolicy(cspString);

		// TODO: add role-base there(before the super.configure(http))
		// http.authorizeRequests().antMatchers("/product-shipped").hasRole("SUPPER_HERO");
		// //ROLE_SUPPER_HERO
		// http.authorizeRequests().antMatchers("/product-shipped").hasAuthority("SUPPER_USER");
		// //SUPPER_HERO

		http.addFilterAfter(new CustomAuthenticationFilter(userDetailsService),
				RequestHeaderAuthenticationFilter.class);

	}

	public class CustomAuthenticationFilter extends GenericFilterBean {

		private CustomUserDetailsService userDetailsService;

		public CustomAuthenticationFilter(CustomUserDetailsService userDetailsService) {
			this.userDetailsService = userDetailsService;
		}

		@Override
		public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
				throws IOException, ServletException {

			HttpServletRequest request = (HttpServletRequest) req;
			HttpServletResponse response = (HttpServletResponse) resp;

			log.debug("==in WebSecurityConfigForRoles, doFilter:" + request.getRequestURI());

			if (SecurityContextHolder.getContext().getAuthentication() != null) {
				Object originalPrincipal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				if (originalPrincipal instanceof String) {
					String principal = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

					if (!principal.isEmpty()) {
						String sgAccountId = userProfileBusinessService
								.getSgAccountIdFromPrincipal(GenericServiceModel.fromGSMJSONString(principal));

						log.debug("sgAccountId {} is extracted from SG authentication", sgAccountId);

						if (sgAccountId != null) {
							Locale locale = LocaleContextHolder.getLocale();
							CustomUserDetails customUserDetails = userDetailsService.getUserBySgAccountId(sgAccountId,
									locale);
							List<GrantedAuthority> updatedAuthorities = new ArrayList<GrantedAuthority>();
							updatedAuthorities.addAll(customUserDetails.getAuthorities());
							updatedAuthorities
									.addAll(SecurityContextHolder.getContext().getAuthentication().getAuthorities());

							SecurityContext securityContext = SecurityContextHolder.getContext();

							securityContext.setAuthentication(new UsernamePasswordAuthenticationToken(customUserDetails,
									SecurityContextHolder.getContext().getAuthentication().getCredentials(),
									updatedAuthorities));
						}
					}
				}
			}
			chain.doFilter(request, response);

		}
	}

}
