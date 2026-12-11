package vn.edu.hcmute.week14.vd3.web;

import vn.edu.hcmute.week14.vd3.service.AuthService;
import vn.edu.hcmute.week14.vd3.dto.RegisterForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {
    private final AuthService auth;

    public AuthController(AuthService auth) {
        this.auth = auth;
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("form", new RegisterForm());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegisterForm form, BindingResult errors, Model model, RedirectAttributes redirect) {
        if (errors.hasErrors()) {
            return "auth/register";
        }
        try {
            auth.register(form);
            redirect.addAttribute("email", form.getEmail());
            return "redirect:/verify-otp";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "auth/register";
        }
    }

    @GetMapping("/verify-otp")
    public String verifyPage(@RequestParam(defaultValue = "") String email, Model model) {
        model.addAttribute("email", email);
        return "auth/verify";
    }

    @PostMapping("/verify-otp")
    public String verify(@RequestParam String email, @RequestParam String code, Model model, RedirectAttributes redirect) {
        if (auth.confirmRegistration(email, code)) {
            redirect.addFlashAttribute("success", "Đăng ký thành công. Hãy đăng nhập.");
            return "redirect:/login";
        }
        model.addAttribute("email", email);
        model.addAttribute("error", "OTP sai, hết hạn hoặc quá số lần thử.");
        return "auth/verify";
    }

    @PostMapping("/resend-otp")
    public String resend(@RequestParam String email, Model model, RedirectAttributes redirect) {
        try {
            auth.resendRegistration(email);
            redirect.addFlashAttribute("success", "Đã gửi lại OTP.");
            redirect.addAttribute("email", email);
            return "redirect:/verify-otp";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("email", email);
            model.addAttribute("error", ex.getMessage());
            return "auth/verify";
        }
    }

    @GetMapping("/forgot-password")
    public String forgotPage() {
        return "auth/forgot";
    }

    @PostMapping("/forgot-password")
    public String forgot(@RequestParam String email, Model model, RedirectAttributes redirect) {
        try {
            auth.forgot(email);
            redirect.addAttribute("email", email);
            redirect.addFlashAttribute("success", "Nếu tài khoản tồn tại, mã OTP đã được gửi.");
            return "redirect:/reset-password";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "auth/forgot";
        }
    }

    @GetMapping("/reset-password")
    public String resetPage(@RequestParam(defaultValue = "") String email, Model model) {
        model.addAttribute("email", email);
        return "auth/reset";
    }

    @PostMapping("/reset-password")
    public String reset(@RequestParam String email, @RequestParam String code, @RequestParam String password, @RequestParam String confirm, Model model, RedirectAttributes redirect) {
        if (password.equals(confirm) && auth.reset(email, code, password)) {
            redirect.addFlashAttribute("success", "Đã đổi mật khẩu.");
            return "redirect:/login";
        }
        model.addAttribute("email", email);
        model.addAttribute("error", "OTP hoặc mật khẩu không hợp lệ.");
        return "auth/reset";
    }
}
