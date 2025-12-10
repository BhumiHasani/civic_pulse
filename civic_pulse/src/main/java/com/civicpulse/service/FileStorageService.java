package com.civicpulse.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class FileStorageService {
    private final Path uploadDir;
    public FileStorageService(@Value("${app.upload.dir:uploads}") String uploadDir) {
        this.uploadDir = Paths.get(uploadDir);
        try { Files.createDirectories(this.uploadDir); } catch (IOException ignored) {}
    }
    public String store(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) return null;
        String name = file.getOriginalFilename();
        String ext = "";
        if (name != null && name.contains(".")) ext = name.substring(name.lastIndexOf('.'));
        String fname = UUID.randomUUID().toString() + ext;
        Path dest = uploadDir.resolve(fname);
        Files.copy(file.getInputStream(), dest, StandardCopyOption.REPLACE_EXISTING);
        return "/uploads/" + fname;
    }
}
