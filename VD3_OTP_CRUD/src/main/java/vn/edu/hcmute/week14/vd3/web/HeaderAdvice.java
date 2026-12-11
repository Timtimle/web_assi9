package vn.edu.hcmute.week14.vd3.web;

import vn.edu.hcmute.week14.vd3.repository.UserRepository;
import vn.edu.hcmute.week14.vd3.dto.UserDTO;
import vn.edu.hcmute.week14.vd3.mapper.UserMapper;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.security.core.Authentication;

@ControllerAdvice
public class HeaderAdvice {
    private final UserRepository users;
    private final UserMapper mapper;

    public HeaderAdvice(UserRepository users, UserMapper mapper) {
        this.users = users;
        this.mapper = mapper;
    }

    @ModelAttribute("viewer")
    public UserDTO current(Authentication auth) {
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return null;
        }
        return users.findByUsernameIgnoreCase(auth.getName()).map(mapper::toDto).orElse(null);
    }
}
