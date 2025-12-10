package com.algonive.filesizecalculator.controller;

import com.algonive.filesizecalculator.dto.AnalysisResult;
import com.algonive.filesizecalculator.service.FileAnalyzer;
import com.algonive.filesizecalculator.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileStorageService storageService;
    private final FileAnalyzer analyzer;

    @Autowired
    public FileController(FileStorageService storageService, FileAnalyzer analyzer) {
        this.storageService = storageService;
        this.analyzer = analyzer;
    }

    /**
     * Uploads a file, stores it to disk, analyzes it, and returns the AnalysisResult as JSON.
     * Field name in the multipart form must be "file".
     */
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadAndAnalyze(@RequestPart("file") MultipartFile file) {
        try {
            if (file == null || file.isEmpty()) {
                return ResponseEntity.badRequest().body("No file provided or file is empty.");
            }

            // store file to configured storage location
            Path saved = storageService.storeFile(file);

            // analyze saved file
            AnalysisResult result = analyzer.analyze(saved.toFile());

            return ResponseEntity.ok(result);
        } catch (Exception ex) {
            // Return simple error message and 500 status. In production we can refine error handling.
            return ResponseEntity.status(500).body("Failed to process file: " + ex.getMessage());
        }
    }
}
