package com.edupulse.gateway;
import javax.crypto.spec.SecretKeySpec; import java.nio.charset.StandardCharsets;
import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration; import org.springframework.security.config.web.server.ServerHttpSecurity; import org.springframework.security.oauth2.jwt.*; import org.springframework.security.web.server.SecurityWebFilterChain;
@Configuration public class GatewaySecurityConfig {
 @Bean ReactiveJwtDecoder jwtDecoder(){return NimbusReactiveJwtDecoder.withSecretKey(new SecretKeySpec("EduPulseDemoSecretKeyChangeThisToAtLeast32Bytes!".getBytes(StandardCharsets.UTF_8),"HmacSHA256")).macAlgorithm(org.springframework.security.oauth2.jose.jws.MacAlgorithm.HS256).build();}
 @Bean SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
  return http.csrf(c->c.disable()).authorizeExchange(ex->ex.pathMatchers("/api/auth/login","/auth/login","/actuator/health").permitAll().anyExchange().authenticated()).oauth2ResourceServer(o->o.jwt(jwt->{})).build();
 }
}
