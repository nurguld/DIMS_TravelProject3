package com.sau.travelpro3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Collection;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityFilterConfig {

    private final RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

    private final UserDetailsService userDetailsService;

    public SecurityFilterConfig(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/login", "/register", "/access-denied", "/error", "/images/**", "/css/**").permitAll()
                        .requestMatchers("/api/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/passenger/add", "/passenger/update/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/passenger/add", "/passenger/update").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/passenger/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/passenger/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/passenger/all", "/passenger/{id}").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/bus/add", "/bus/update/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/bus/add", "/bus/update").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/bus/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/bus/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/bus/all", "/bus/{id}").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/travel/add", "/travel/update/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/travel/add", "/travel/update").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/travel/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/travel/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/travel/all", "/travel/{id}").hasAnyRole("USER", "ADMIN")
                        .anyRequest().authenticated())

                .formLogin(login -> login
                        .loginPage("/login")
                        .successHandler((request, response, authentication) -> {
                            Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

                            String role = authorities.stream()
                                    .map(GrantedAuthority::getAuthority)
                                    .filter(authority -> authority.startsWith("ROLE_"))
                                    .map(authority -> authority.substring(5))
                                    .findFirst()
                                    .orElse("");

                            switch(role){
                                case "USER":
                                    redirectStrategy.sendRedirect(request, response, "/bus/all"); // Example redirect for project context
                                    break;
                                case "ADMIN":
                                    redirectStrategy.sendRedirect(request, response, "/passenger/all"); // Example redirect for project context
                                    break;
                                default:
                                    redirectStrategy.sendRedirect(request, response, "/");
                            }
                        }))

                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/access-denied"))

                .logout(logout -> logout
                        .logoutUrl("/logout").logoutSuccessUrl("/").clearAuthentication(true)
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService);
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }
}
