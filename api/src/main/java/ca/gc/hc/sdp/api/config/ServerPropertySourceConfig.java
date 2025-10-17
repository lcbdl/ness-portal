package ca.gc.hc.sdp.api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;

@Configuration
@Profile({"!dev"})
@PropertySource("file:${catalina.home}/conf/sdp-api.properties")
public class ServerPropertySourceConfig {
}
