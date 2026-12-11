package vn.edu.hcmute.week14.vd3.service;

import vn.edu.hcmute.week14.vd3.entity.*;
import vn.edu.hcmute.week14.vd3.repository.*;
import vn.edu.hcmute.week14.vd3.dto.*;
import vn.edu.hcmute.week14.vd3.mapper.*;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder encoder;
    private final UserMapper mapper;
    private final ProductRepository products;

    public UserService(UserRepository users, RoleRepository roles, PasswordEncoder encoder, UserMapper mapper, ProductRepository products) {
        this.users = users;
        this.roles = roles;
        this.encoder = encoder;
        this.mapper = mapper;
        this.products = products;
    }

    public Page<UserDTO> search(String q, int page) {
        return users.search(q, PageRequest.of(Math.max(page, 0), 8, Sort.by("id").descending())).map((u)->{
            UserDTO dto = mapper.toDto(u);
            dto.setProductCount(products.countByOwnerId(u.getId()));
            return dto;
        });
    }

    public UserForm form(Long id) {
        var u = users.findById(id).orElseThrow();
        UserForm f = new UserForm();
        f.setUsername(u.getUsername());
        f.setEmail(u.getEmail());
        f.setFullName(u.getFullName());
        f.setRoleName(u.getRole().getName());
        f.setEnabled(u.isEnabled());
        return f;
    }

    @Transactional
    public void save(Long id, UserForm f) {
        var u = id == null ? mapper.toEntity(f) : users.findById(id).orElseThrow();
        var sameUsername = users.findByUsernameIgnoreCase(f.getUsername());
        var sameEmail = users.findByEmailIgnoreCase(f.getEmail());
        if (sameUsername.isPresent() && !sameUsername.get().getId().equals(id)) {
            throw new IllegalArgumentException("Username đã tồn tại.");
        }
        if (sameEmail.isPresent() && !sameEmail.get().getId().equals(id)) {
            throw new IllegalArgumentException("Email đã tồn tại.");
        }
        u.setUsername(f.getUsername().trim());
        u.setEmail(f.getEmail().trim().toLowerCase());
        u.setFullName(f.getFullName().trim());
        u.setEnabled(f.isEnabled());
        u.setRole(roles.findByName(f.getRoleName()).orElseThrow(()->new IllegalArgumentException("Vai trò không hợp lệ.")));
        if (f.getPassword() != null && !f.getPassword().isBlank()) {
            if (f.getPassword().length() < 6) {
                throw new IllegalArgumentException("Mật khẩu ít nhất 6 ký tự.");
            }
            u.setPassword(encoder.encode(f.getPassword()));
        } else if (id == null) {
            throw new IllegalArgumentException("Cần nhập mật khẩu cho tài khoản mới.");
        }
        users.save(u);
    }

    @Transactional
    public void delete(Long id, String username) {
        var u = users.findById(id).orElseThrow();
        if (u.getUsername().equalsIgnoreCase(username)) {
            throw new IllegalArgumentException("Không thể xóa tài khoản đang đăng nhập.");
        }
        users.delete(u);
    }
}
