package vn.edu.hcmute.week14.vd3.service;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import javax.imageio.ImageIO;
import java.io.*;
import java.nio.file.*;
import java.util.*;

@Service
public class ImageService {
    private final ObjectProvider<Cloudinary> cloudinary;

    public ImageService(ObjectProvider<Cloudinary> cloudinary) {
        this.cloudinary = cloudinary;
    }

    public String upload(MultipartFile f) {
        if (f == null || f.isEmpty()) {
            return null;
        }
        try {
            if (f.getSize() > 5000000L) {
                throw new IllegalArgumentException("Ảnh phải nhỏ hơn 5MB.");
            }
            byte[] content = f.getBytes();
            if (ImageIO.read(new ByteArrayInputStream(content)) == null) {
                throw new IllegalArgumentException("File không phải hình ảnh hợp lệ.");
            }
            Cloudinary cloud = cloudinary.getIfAvailable();
            if (cloud != null) {
                @SuppressWarnings("unchecked")
                Map<String, Object> result = cloud.uploader().upload(content, Map.of("folder", "hcmute-week14", "resource_type", "image"));
                return String.valueOf(result.get("secure_url"));
            }
            String original = f.getOriginalFilename() == null ? "" : f.getOriginalFilename().toLowerCase(Locale.ROOT);
            String ext = original.endsWith(".png") ? ".png" : original.endsWith(".webp") ? ".webp" : ".jpg";
            Path dir = Path.of("uploads").toAbsolutePath().normalize();
            Files.createDirectories(dir);
            String name = UUID.randomUUID() + ext;
            Files.write(dir.resolve(name), content, StandardOpenOption.CREATE_NEW);
            return "/uploads/" + name;
        } catch (IOException e) {
            throw new IllegalArgumentException("Không thể upload hình ảnh.", e);
        }
    }
}
