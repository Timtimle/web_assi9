package vn.edu.hcmute.week14.vd3.service;

import vn.edu.hcmute.week14.vd3.repository.OtpRepository;
import vn.edu.hcmute.week14.vd3.entity.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.*;
import java.security.SecureRandom;

@Service
public class OtpService {
    private final OtpRepository repo;
    private final MailDeliveryService mail;
    private final PasswordEncoder encoder;
    private final SecureRandom rng = new SecureRandom();

    public OtpService(OtpRepository r, MailDeliveryService m, PasswordEncoder e) {
        repo = r;
        mail = m;
        encoder = e;
    }

    @Transactional
    public void issue(String email, OtpPurpose purpose) {
        email = email.trim().toLowerCase();
        var last = repo.findTopByEmailIgnoreCaseAndPurposeOrderByCreatedAtDesc(email, purpose);
        if (last.isPresent() && last.get().getCreatedAt().isAfter(Instant.now().minusSeconds(60))) {
            throw new IllegalArgumentException("Vui lòng đợi 60 giây trước khi gửi lại mã.");
        }
        repo.deleteByEmailIgnoreCaseAndPurpose(email, purpose);
        String code = String.format("%06d", rng.nextInt(1000000));
        OtpToken otp = new OtpToken();
        otp.setEmail(email);
        otp.setPurpose(purpose);
        otp.setCodeHash(encoder.encode(code));
        otp.setExpiresAt(Instant.now().plusSeconds(600));
        repo.saveAndFlush(otp);
        mail.sendOtp(email, code, purpose.name());
    }

    @Transactional
    public boolean consume(String email, OtpPurpose purpose, String code) {
        var opt = repo.findTopByEmailIgnoreCaseAndPurposeOrderByCreatedAtDesc(email.trim(), purpose);
        if (opt.isEmpty()) {
            return false;
        }
        var otp = opt.get();
        if (otp.getConsumedAt() != null || otp.getExpiresAt().isBefore(Instant.now()) || otp.getAttempts() >= 5) {
            return false;
        }
        otp.setAttempts(otp.getAttempts() + 1);
        if (code == null || !encoder.matches(code, otp.getCodeHash())) {
            return false;
        }
        otp.setConsumedAt(Instant.now());
        return true;
    }
}
