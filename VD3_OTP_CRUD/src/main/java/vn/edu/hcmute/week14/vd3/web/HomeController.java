package vn.edu.hcmute.week14.vd3.web;

import vn.edu.hcmute.week14.vd3.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final UserRepository users;
    private final ProductRepository products;

    public HomeController(UserRepository u, ProductRepository p) {
        users = u;
        products = p;
    }

    @GetMapping("/")
    public String home(Model model, Authentication auth) {
        model.addAttribute("totalUsers", users.count());
        model.addAttribute("totalProducts", products.count());
        users.findByUsernameIgnoreCase(auth.getName()).ifPresent((u)->model.addAttribute("myProducts", products.countByOwnerId(u.getId())));
        return "home";
    }

    @GetMapping("/denied")
    public String denied() {
        return "denied";
    }
}
