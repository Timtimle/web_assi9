package vn.edu.hcmute.week14.vd3.config;

import com.cloudinary.Cloudinary;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Map;

@Configuration
public class CloudinaryConfig {

    @Bean
    @ConditionalOnProperty(name = "app.images.cloudinary.enabled", havingValue = "true")
    Cloudinary cloudinary(@Value("${CLOUDINARY_CLOUD_NAME}")
    String cloud, @Value("${CLOUDINARY_API_KEY}")
    String key, @Value("${CLOUDINARY_API_SECRET}")
    String secret) {
        return new Cloudinary(Map.of("cloud_name", cloud, "api_key", key, "api_secret", secret, "secure", true));
    }
}
