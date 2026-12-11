package vn.edu.hcmute.week14.vd3.config;

import vn.edu.hcmute.week14.vd3.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(UserRepository users) {
        return (identifier)->{
            var u = users.findForLogin(identifier).orElseThrow(()->new UsernameNotFoundException("Unknown account"));
            return User.withUsername(u.getUsername()).password(u.getPassword()).roles(u.getRole().getName()).disabled(!u.isEnabled()).build();
        };
    }

    @Bean
    SecurityFilterChain chain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((auth)->auth.requestMatchers("/login", "/register", "/verify-otp", "/resend-otp", "/forgot-password", "/reset-password", "/css/**", "/uploads/**", "/error").permitAll().requestMatchers("/users/**").hasRole("ADMIN").anyRequest().authenticated()).formLogin((form)->form.loginPage("/login").loginProcessingUrl("/login").usernameParameter("identifier").defaultSuccessUrl("/", true).permitAll()).logout((logout)->logout.logoutSuccessUrl("/login?logout")).exceptionHandling((ex)->ex.accessDeniedPage("/denied"));
        return http.build();
    }
}
