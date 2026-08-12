package com.example.printing.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    @Autowired
    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    public String uploadFile(MultipartFile file) throws IOException {
        // Allow all file formats (PDF, ZIP, DOCX, etc.)
        Map<String, Object> uploadParams = ObjectUtils.asMap(
                "resource_type", "raw", // "raw" supports any non-image/video file
                "use_filename", true,
                "unique_filename", true,
                "overwrite", false
        );

        Map result = cloudinary.uploader().upload(file.getInputStream(), uploadParams);
        return result.get("secure_url").toString();
    }

    public String generateDownloadUrl(String publicId) {
        return cloudinary.url()
                .secure(true)
                .resourceType("raw")
                .generate(publicId);
    }
}
