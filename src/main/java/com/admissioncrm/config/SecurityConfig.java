package com.admissioncrm.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.config.Customizer;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/dashboard/**").hasRole("MANAGEMENT")
                .requestMatchers("/admission/**").hasRole("OFFICER")
                .requestMatchers("/applicant/**").hasRole("OFFICER")
                .requestMatchers("/institution/**", "/campus/**", "/department/**", "/program/**", "/seat-matrix/**")
                    .hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService users() {

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN")
                .build();

        UserDetails officer = User.builder()
                .username("officer")
                .password(passwordEncoder().encode("officer123"))
                .roles("OFFICER")
                .build();

        UserDetails management = User.builder()
                .username("management")
                .password(passwordEncoder().encode("manage123"))
                .roles("MANAGEMENT")
                .build();

        return new InMemoryUserDetailsManager(admin, officer, management);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}