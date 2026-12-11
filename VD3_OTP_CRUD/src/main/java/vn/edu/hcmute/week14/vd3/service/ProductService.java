package vn.edu.hcmute.week14.vd3.service;

import vn.edu.hcmute.week14.vd3.entity.*;
import vn.edu.hcmute.week14.vd3.repository.*;
import vn.edu.hcmute.week14.vd3.dto.*;
import vn.edu.hcmute.week14.vd3.mapper.*;
import org.springframework.data.domain.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProductService {
    private final ProductRepository products;
    private final UserRepository users;
    private final ProductMapper mapper;
    private final ImageService images;

    public ProductService(ProductRepository p, UserRepository u, ProductMapper m, ImageService i) {
        products = p;
        users = u;
        mapper = m;
        images = i;
    }

    private UserAccount me(String username) {
        return users.findByUsernameIgnoreCase(username).orElseThrow();
    }

    private boolean admin(UserAccount u) {
        return "ADMIN".equals(u.getRole().getName());
    }

    private Product allowed(Long id, UserAccount u) {
        Product product = products.findById(id).orElseThrow();
        if (!admin(u) && !product.getOwner().getId().equals(u.getId())) {
            throw new AccessDeniedException("Không sở hữu sản phẩm.");
        }
        return product;
    }

    public Page<ProductDTO> search(String username, String q, int page) {
        var u = me(username);
        Pageable pageable = PageRequest.of(Math.max(page, 0), 8, Sort.by("id").descending());
        return (admin(u) ? products.searchAll(q, pageable) : products.searchOwner(u.getId(), q, pageable)).map(mapper::toDto);
    }

    public ProductForm form(String username, Long id) {
        var product = allowed(id, me(username));
        ProductForm f = new ProductForm();
        f.setName(product.getName());
        f.setDescription(product.getDescription());
        f.setPrice(product.getPrice());
        return f;
    }

    @Transactional
    public void save(String username, Long id, ProductForm form, MultipartFile image) {
        var u = me(username);
        Product product = id == null ? mapper.toEntity(form) : allowed(id, u);
        if (id == null) product.setOwner(u); else mapper.update(form, product);
        product.setName(form.getName().trim());
        product.setPrice(form.getPrice());
        product.setDescription(form.getDescription());
        String url = images.upload(image);
        if (url != null) product.setImageUrl(url);
        products.save(product);
    }

    @Transactional
    public void delete(String username, Long id) {
        products.delete(allowed(id, me(username)));
    }
}
