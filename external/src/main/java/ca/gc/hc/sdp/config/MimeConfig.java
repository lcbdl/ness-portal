package ca.gc.hc.sdp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Configuration
@PropertySource("classpath:mime.properties")
@Component
public class MimeConfig {

	@Autowired
	Environment env;

	public String getMimeIcon(String mimeType) {
		String type = env.getProperty("mime." + mimeType + ".type");
		String icon = env.getProperty("mime." + type + ".icon");
		if (icon == null) {
			icon = env.getProperty("mime.default.icon");
		}
		return icon;
	}
}
