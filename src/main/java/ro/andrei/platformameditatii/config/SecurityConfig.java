package ro.andrei.platformameditatii.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// main configuration for application security and access rules
@Configuration
public class SecurityConfig {

    private final CustomSuccessHandler customSuccessHandler;

    // constructor injection for the success handler component
    public SecurityConfig(CustomSuccessHandler customSuccessHandler) {
        this.customSuccessHandler = customSuccessHandler;
    }

    // defines the password encoder for secure storage
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // configures web security rules and login behavior
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // allows public access to these specific paths
                        .requestMatchers("/", "/creare-cont", "/register", "/images/**", "/css/**", "/despre", "/contact", "/contact/").permitAll()
                        // allows only users with admin role to access the dashboard
                        .requestMatchers("/dashboard/**").hasRole("ADMIN")
                        // requires login for any other page not listed above
                        .anyRequest().authenticated()
                )
                // configures the custom login page and redirection logic
                .formLogin(form -> form
                        .loginPage("/login")
                        .successHandler(customSuccessHandler)
                        .permitAll()
                )
                // configures logout redirection
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                // disables csrf for local development and simplified form handling
                .csrf(csrf -> csrf.disable());

        return http.build();
    }
}