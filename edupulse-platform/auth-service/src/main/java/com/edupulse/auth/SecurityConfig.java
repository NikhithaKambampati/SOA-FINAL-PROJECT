package com.edupulse.auth;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.web.SecurityFilterChain;
import java.nio.charset.StandardCharsets;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService users(PasswordEncoder e){return new InMemoryUserDetailsManager(
  User.withUsername("faculty").password(e.encode("faculty123")).roles("FACULTY").build(),
  User.withUsername("admin").password(e.encode("admin123")).roles("ADMIN").build());}
 @Bean JwtEncoder jwtEncoder(){byte[] key=AuthUtil.secret().getBytes(StandardCharsets.UTF_8);return new NimbusJwtEncoder(new com.nimbusds.jose.jwk.source.ImmutableSecret<>(new SecretKeySpec(key,"HmacSHA256")));}
 @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
  return http.csrf(c->c.disable()).authorizeHttpRequests(a->a.requestMatchers("/auth/login","/actuator/health").permitAll().anyRequest().authenticated()).httpBasic(Customizer.withDefaults()).build();
 }
}
