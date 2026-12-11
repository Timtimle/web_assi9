package vn.edu.hcmute.week14.vd3.service;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class MailDeliveryService {
    private static final Logger log = LoggerFactory.getLogger(MailDeliveryService.class);
    private final ObjectProvider<JavaMailSender> sender;
    private final boolean enabled;

    public MailDeliveryService(ObjectProvider<JavaMailSender> sender, @Value("${app.mail.enabled:false}")
    boolean enabled) {
        this.sender = sender;
        this.enabled = enabled;
    }

    public void sendOtp(String email, String otp, String purpose) {
        if (!enabled) {
            log.warn("LOCAL DEVELOPMENT OTP for {} ({}) = {}", email, purpose, otp);
            return;
        }
        JavaMailSender mail = sender.getIfAvailable();
        if (mail == null) {
            throw new IllegalStateException("Configure SPRING_MAIL_* before enabling email");
        }
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Your verification code");
        msg.setText("OTP: " + otp + ". Expires in 10 minutes.");
        mail.send(msg);
    }
}
