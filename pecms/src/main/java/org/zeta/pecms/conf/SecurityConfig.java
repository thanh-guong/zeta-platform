package org.zeta.pecms.conf;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.zeta.pecms.conf.utils.PecJwtGrantedAuthoritiesConverter;
import org.zeta.pecms.constants.RequestMappingConstants;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Value("${spring.security.oauth2.resourceserver.jwt.audience}")
    private String audiences;

    /**
     * Resource server
     * @param http
     * @return
     * @throws Exception
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        JwtAuthenticationConverter jwtAuthConverter = new JwtAuthenticationConverter();
        jwtAuthConverter.setJwtGrantedAuthoritiesConverter(new PecJwtGrantedAuthoritiesConverter(List.of(audiences)));

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(RequestMappingConstants.REQUEST_MAPPING_H2_CONSOLE + "/**").permitAll()

                        .anyRequest().authenticated()
                )
                .headers(headers -> headers.frameOptions(frame -> frame.disable())) // needed for H2 console
                // OAuth2 Resource Server (JWT)
                //.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults())); // TODO remove
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                // .jwkSetUri("http://userms:9020/oauth2/jwks") // TODO remove
                                .jwtAuthenticationConverter(jwtAuthConverter)
                        )
                );
        return http.build();
    }
}
