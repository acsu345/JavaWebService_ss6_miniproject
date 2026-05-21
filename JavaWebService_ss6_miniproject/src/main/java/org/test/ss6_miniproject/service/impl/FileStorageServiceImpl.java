package org.test.ss6_miniproject.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FileStorageServiceImpl {

    @Value("${file.upload-dir:./uploads}")
    private String uploadDir;

    public void deleteFile(String fileName) throws IOException {
        if (fileName == null || fileName.isEmpty()) {
            return;
        }
        String actualFileName = fileName;
        if (fileName.startsWith("/uploads/")) {
            actualFileName = fileName.substring("/uploads/".length());
        } else if (fileName.startsWith("uploads/")) {
            actualFileName = fileName.substring("uploads/".length());
        }

        Path filePath = Paths.get(uploadDir).resolve(actualFileName).normalize();
        Files.deleteIfExists(filePath);
    }
}
