package vn.edu.hcmute.week14.vd3.web;

import vn.edu.hcmute.week14.vd3.dto.UserForm;
import vn.edu.hcmute.week14.vd3.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.core.Authentication;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q, @RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("page", service.search(q, page));
        model.addAttribute("q", q);
        return "users/list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("form", new UserForm());
        model.addAttribute("editId", null);
        return "users/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("form") UserForm form, BindingResult errors, Model model, RedirectAttributes redirect) {
        if (errors.hasErrors()) {
            model.addAttribute("editId", null);
            return "users/form";
        }
        try {
            service.save(null, form);
            redirect.addFlashAttribute("success", "Đã tạo người dùng.");
            return "redirect:/users";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("editId", null);
            return "users/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("form", service.form(id));
        model.addAttribute("editId", id);
        return "users/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("form") UserForm form, BindingResult errors, Model model, RedirectAttributes redirect) {
        if (errors.hasErrors()) {
            model.addAttribute("editId", id);
            return "users/form";
        }
        try {
            service.save(id, form);
            redirect.addFlashAttribute("success", "Đã cập nhật người dùng.");
            return "redirect:/users";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("editId", id);
            return "users/form";
        }
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Authentication auth, RedirectAttributes redirect) {
        try {
            service.delete(id, auth.getName());
            redirect.addFlashAttribute("success", "Đã xóa.");
        } catch (IllegalArgumentException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/users";
    }
}
