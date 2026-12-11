package vn.edu.hcmute.week14.vd2.config;

import vn.edu.hcmute.week14.vd2.entity.*;
import vn.edu.hcmute.week14.vd2.repository.*;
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
            Role userRole = roles.findByName("USER").orElseGet(()->roles.save(new Role("USER")));
            if (!users.existsByEmailIgnoreCase("admin@example.test")) {
                UserAccount u = new UserAccount();
                u.setEmail("admin@example.test");
                u.setFullName("Demo Administrator");
                u.setPassword(encoder.encode("Admin@123"));
                u.setRole(admin);
                u.setEnabled(true);
                u.setUsername("admin");
                u.setImageUrl("https://ui-avatars.com/api/?name=Demo+Administrator");
                users.save(u);
            }
            if (!users.existsByEmailIgnoreCase("user@example.test")) {
                UserAccount u = new UserAccount();
                u.setEmail("user@example.test");
                u.setFullName("Demo Student");
                u.setPassword(encoder.encode("User@123"));
                u.setRole(userRole);
                u.setEnabled(true);
                u.setUsername("student");
                u.setImageUrl("https://ui-avatars.com/api/?name=Demo+Student");
                users.save(u);
            }
        };
    }
}
