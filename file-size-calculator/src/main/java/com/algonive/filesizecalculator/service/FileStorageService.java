package com.algonive.filesizecalculator.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileStorageService {

    private final Path storageLocation;

    public FileStorageService(@Value("${file.storage.location}") String storageDir) throws IOException {
        this.storageLocation = Paths.get(storageDir).toAbsolutePath().normalize();
        Files.createDirectories(this.storageLocation);
    }

    public Path storeFile(MultipartFile file) throws IOException {
        String filename = StringUtils.cleanPath(file.getOriginalFilename());

        if (filename.contains("..")) {
            throw new IOException("Invalid filename: " + filename);
        }

        Path targetLocation = this.storageLocation.resolve(filename);

        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        return targetLocation;
    }
}
