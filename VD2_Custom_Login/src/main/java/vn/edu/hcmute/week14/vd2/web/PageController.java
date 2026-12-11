package vn.edu.hcmute.week14.vd2.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import vn.edu.hcmute.week14.vd2.repository.UserRepository;
import vn.edu.hcmute.week14.vd2.mapper.UserMapper;

@Controller
public class PageController {
    private final UserRepository users;
    private final UserMapper mapper;

    public PageController(UserRepository users, UserMapper mapper) {
        this.users = users;
        this.mapper = mapper;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/")
    public String index(Authentication auth, Model model) {
        if (auth != null) users.findForLogin(auth.getName()).ifPresent((u)->model.addAttribute("currentUser", mapper.toDto(u)));
        return "home";
    }
}
