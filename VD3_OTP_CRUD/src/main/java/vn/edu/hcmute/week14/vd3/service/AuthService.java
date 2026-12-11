package vn.edu.hcmute.week14.vd3.service;

import vn.edu.hcmute.week14.vd3.entity.*;
import vn.edu.hcmute.week14.vd3.repository.*;
import vn.edu.hcmute.week14.vd3.dto.RegisterForm;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class AuthService {
    private final UserRepository users;
    private final RoleRepository roles;
    private final OtpService otps;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository u, RoleRepository r, OtpService o, PasswordEncoder p) {
        users = u;
        roles = r;
        otps = o;
        encoder = p;
    }

    @Transactional
    public void register(RegisterForm form) {
        if (!form.getPassword().equals(form.getConfirmPassword())) {
            throw new IllegalArgumentException("Mật khẩu xác nhận không khớp.");
        }
        if (users.existsByUsernameIgnoreCase(form.getUsername())) {
            throw new IllegalArgumentException("Username đã tồn tại.");
        }
        if (users.existsByEmailIgnoreCase(form.getEmail())) {
            throw new IllegalArgumentException("Email đã tồn tại.");
        }
        UserAccount u = new UserAccount();
        u.setUsername(form.getUsername().trim());
        u.setEmail(form.getEmail().trim().toLowerCase());
        u.setFullName(form.getFullName().trim());
        u.setPassword(encoder.encode(form.getPassword()));
        u.setRole(roles.findByName("USER").orElseThrow());
        u.setEnabled(false);
        users.save(u);
        otps.issue(u.getEmail(), OtpPurpose.REGISTER);
    }

    @Transactional
    public boolean confirmRegistration(String email, String code) {
        var u = users.findByEmailIgnoreCase(email).orElse(null);
        if (u == null || u.isEnabled() || !otps.consume(email, OtpPurpose.REGISTER, code)) {
            return false;
        }
        u.setEnabled(true);
        return true;
    }

    @Transactional
    public void resendRegistration(String email) {
        var u = users.findByEmailIgnoreCase(email).orElseThrow(()->new IllegalArgumentException("Email không tồn tại."));
        if (u.isEnabled()) {
            throw new IllegalArgumentException("Tài khoản đã kích hoạt.");
        }
        otps.issue(email, OtpPurpose.REGISTER);
    }

    @Transactional
    public void forgot(String email) {
        if (users.findByEmailIgnoreCase(email).filter(UserAccount::isEnabled).isPresent()) otps.issue(email, OtpPurpose.RESET);
    }

    @Transactional
    public boolean reset(String email, String code, String newPassword) {
        if (newPassword == null || newPassword.length() < 6) {
            return false;
        }
        var u = users.findByEmailIgnoreCase(email).orElse(null);
        if (u == null || !otps.consume(email, OtpPurpose.RESET, code)) {
            return false;
        }
        u.setPassword(encoder.encode(newPassword));
        return true;
    }
}
