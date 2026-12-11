package device_registry_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain security(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/api/devices").hasAnyRole("VIEWER", "ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/devices").hasRole("ADMIN")
                .requestMatchers("/devices").hasAnyRole("VIEWER", "ADMIN")
                .anyRequest().authenticated()
        );

        http.formLogin(login -> login
                .defaultSuccessUrl("/devices", true)
                .permitAll()
        );

        http.logout(logout -> logout.permitAll());

        http.exceptionHandling(ex -> ex
                .defaultAuthenticationEntryPointFor(
                        new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),
                        PathPatternRequestMatcher.withDefaults().matcher("/api/**")
                )
        );

        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public UserDetailsService users(
            PasswordEncoder encoder,
            @Value("${ADMIN_PASSWORD}") String adminPassword,
            @Value("${VIEWER_PASSWORD}") String viewerPassword) {

        return new InMemoryUserDetailsManager(
                User.withUsername("admin")
                        .password(encoder.encode(adminPassword))
                        .roles("ADMIN").build(),

                User.withUsername("viewer")
                        .password(encoder.encode(viewerPassword))
                        .roles("VIEWER").build()
        );
    }
}