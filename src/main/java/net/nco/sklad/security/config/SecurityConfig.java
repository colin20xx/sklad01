package net.nco.sklad.security.config;

import net.nco.sklad.security.CookieBearerTokenResolver;
import net.nco.sklad.security.JwtAuthenticationConverter;
import org.springframework.boot.autoconfigure.web.client.RestTemplateAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final CookieBearerTokenResolver tokenResolver;
    private final JwtAuthenticationConverter jwtConverter;

    public SecurityConfig(CookieBearerTokenResolver tokenResolver, JwtAuthenticationConverter jwtConverter) {
        this.tokenResolver = tokenResolver;
        this.jwtConverter = jwtConverter;
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                        .requestMatchers("/**").permitAll() //.requestMatchers("/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
//                .formLogin(
//                        form -> form.loginPage("/login").defaultSuccessUrl("/", true).permitAll()
//                )
//                .oauth2ResourceServer(
//                        oauth2 -> oauth2.jwt(Customizer.withDefaults())
//                )
//                .logout(Customizer.withDefaults());
                .oauth2ResourceServer(oauth2 -> oauth2
                                .bearerTokenResolver(tokenResolver)
                                .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtConverter))
                );

//                .exceptionHandling(exceptions ->
//                        exceptions.authenticationEntryPoint((request, response, exception) -> { response.sendRedirect("/login"); })
//                );
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}//end class
