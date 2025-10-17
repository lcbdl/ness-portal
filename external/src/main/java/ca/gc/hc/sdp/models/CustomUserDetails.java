package ca.gc.hc.sdp.models;

import java.util.Collection;
import java.util.stream.Collectors;

import ca.gc.hc.sdp.constants.Constants;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.PortalUserDTO;

public class CustomUserDetails implements UserDetails {

	private static final long serialVersionUID = 3235965366822649034L;

	private PortalUserDTO user;

	public CustomUserDetails(final PortalUserDTO _user) {
		this.user = _user;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return user.getRoles().stream().map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
				.collect(Collectors.toList());
	}

	@Override
	public String getPassword() {
		return "";
	}

	@Override
	public String getUsername() {
		if (this.user == null) {
			return null;
		}
		return this.user.getName();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	@Override
	public String toString() {
		return "CustomUserDetails [user=" + user + "]";
	}

	public CodeDescriptionDTO getFpt() {
		if (this.user == null) {
			return null;
		}
		return this.user.getFpt();
	}

	public String getFptId() {
		if (this.user == null || this.user.getFpt() == null) {
			return null;
		}
		return this.user.getFpt().getCode();
	}

	public String getFptDescription() {
		if (this.user == null || this.user.getFpt() == null) {
			return null;
		}
		return this.user.getFpt().getDescription();
	}

	public String getUserProfileId() {
		if (this.user == null) {
			return null;
		}
		return this.user.getUserProfileId();
	}

	public String getPhoneNumber() {
		if (this.user == null) {
			return null;
		}
		return this.user.getPhoneNumber();
	}

	public String getEmail() {
		if (this.user == null) {
			return null;
		}
		return this.user.getEmail();
	}

	public Boolean isAdmin() {
		Boolean admin = false;
		for (GrantedAuthority role : getAuthorities()) {
			if (role.getAuthority().equals("ROLE_" + Constants.ADMIN_ROLE)) {
				admin = true;
			}
		}
		return admin;
	}

}
