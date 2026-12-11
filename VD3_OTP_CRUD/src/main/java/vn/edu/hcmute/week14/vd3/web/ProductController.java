package vn.edu.hcmute.week14.vd3.web;

import vn.edu.hcmute.week14.vd3.dto.ProductForm;
import vn.edu.hcmute.week14.vd3.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.core.Authentication;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q, @RequestParam(defaultValue = "0") int page, Authentication auth, Model model) {
        model.addAttribute("page", service.search(auth.getName(), q, page));
        model.addAttribute("q", q);
        return "products/list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("form", new ProductForm());
        model.addAttribute("editId", null);
        return "products/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("form") ProductForm form, BindingResult errors, @RequestParam(required = false) MultipartFile image, Authentication auth, Model model, RedirectAttributes redirect) {
        if (errors.hasErrors()) {
            model.addAttribute("editId", null);
            return "products/form";
        }
        try {
            service.save(auth.getName(), null, form, image);
            redirect.addFlashAttribute("success", "Đã tạo sản phẩm.");
            return "redirect:/products";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("editId", null);
            return "products/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Authentication auth, Model model) {
        model.addAttribute("form", service.form(auth.getName(), id));
        model.addAttribute("editId", id);
        return "products/form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @Valid @ModelAttribute("form") ProductForm form, BindingResult errors, @RequestParam(required = false) MultipartFile image, Authentication auth, Model model, RedirectAttributes redirect) {
        if (errors.hasErrors()) {
            model.addAttribute("editId", id);
            return "products/form";
        }
        try {
            service.save(auth.getName(), id, form, image);
            redirect.addFlashAttribute("success", "Đã cập nhật sản phẩm.");
            return "redirect:/products";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("editId", id);
            return "products/form";
        }
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Authentication auth, RedirectAttributes redirect) {
        service.delete(auth.getName(), id);
        redirect.addFlashAttribute("success", "Đã xóa sản phẩm.");
        return "redirect:/products";
    }
}
