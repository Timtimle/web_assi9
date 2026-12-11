package vn.edu.hcmute.week14.vd2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.*;
import vn.edu.hcmute.week14.vd2.repository.UserRepository;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(UserRepository users) {
        return (identifier)->{
            var u = users.findForLogin(identifier).orElseThrow(()->new UsernameNotFoundException("Tài khoản không tồn tại"));
            return new vn.edu.hcmute.week14.vd2.security.DemoPrincipal(u);
        };
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((auth)->auth.requestMatchers("/login", "/css/**", "/error").permitAll().anyRequest().authenticated()).formLogin((form)->form.loginPage("/login").loginProcessingUrl("/login").usernameParameter("identifier").defaultSuccessUrl("/", true).permitAll()).logout((logout)->logout.logoutSuccessUrl("/login?logout"));
        return http.build();
    }
}
