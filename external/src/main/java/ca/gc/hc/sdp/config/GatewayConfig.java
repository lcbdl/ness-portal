package ca.gc.hc.sdp.config;

import ca.gc.hc.pathfinder.config.ApplicationContextConfig;
import org.springframework.context.annotation.*;

@Configuration
@Profile({"!noGateway"})
@Import(ApplicationContextConfig.class)
public class GatewayConfig {
}
