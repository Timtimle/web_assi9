package vn.edu.hcmute.week14.vd2.security;

import vn.edu.hcmute.week14.vd2.entity.UserAccount;
import org.springframework.security.core.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.*;

public class DemoPrincipal implements UserDetails {
    private final Long id;
    private final String username;
    private final String email;
    private final String fullName;
    private final String imageUrl;
    private final String password;
    private final String role;
    private final boolean enabled;

    public DemoPrincipal(UserAccount u) {
        id = u.getId();
        username = u.getUsername();
        email = u.getEmail();
        fullName = u.getFullName();
        imageUrl = u.getImageUrl();
        password = u.getPassword();
        role = u.getRole().getName();
        enabled = u.isEnabled();
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }
}
