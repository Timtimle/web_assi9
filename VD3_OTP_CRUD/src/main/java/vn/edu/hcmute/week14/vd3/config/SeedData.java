package vn.edu.hcmute.week14.vd3.config;

import vn.edu.hcmute.week14.vd3.entity.*;
import vn.edu.hcmute.week14.vd3.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SeedData {

    @Bean
    CommandLineRunner seed(RoleRepository roles, UserRepository users, PasswordEncoder encoder) {
        return (args)->{
            Role admin = roles.findByName("ADMIN").orElseGet(()->roles.save(new Role("ADMIN")));
            Role regular = roles.findByName("USER").orElseGet(()->roles.save(new Role("USER")));
            if (!users.existsByEmailIgnoreCase("admin@example.test")) {
                UserAccount u = new UserAccount();
                u.setUsername("admin");
                u.setEmail("admin@example.test");
                u.setFullName("Demo Admin");
                u.setPassword(encoder.encode("Admin@123"));
                u.setRole(admin);
                u.setEnabled(true);
                users.save(u);
            }
            if (!users.existsByEmailIgnoreCase("user@example.test")) {
                UserAccount u = new UserAccount();
                u.setUsername("student");
                u.setEmail("user@example.test");
                u.setFullName("Demo Student");
                u.setPassword(encoder.encode("User@123"));
                u.setRole(regular);
                u.setEnabled(true);
                users.save(u);
            }
        };
    }
}
