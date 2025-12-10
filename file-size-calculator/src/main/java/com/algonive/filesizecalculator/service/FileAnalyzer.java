package com.algonive.filesizecalculator.service;

import com.algonive.filesizecalculator.dto.AnalysisResult;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class FileAnalyzer {

    private static final Pattern WORD_PATTERN = Pattern.compile("\\b\\w+\\b");

    public AnalysisResult analyze(File file) throws IOException {

        if (!file.exists()) {
            throw new IOException("File not found: " + file.getName());
        }

        String extension = getExtension(file.getName()).toLowerCase();
        String text;

        if (extension.equals("pdf")) {
            text = extractTextFromPdf(file);
        } else {
            text = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
        }

        return buildResult(file, text);
    }

    private String extractTextFromPdf(File pdfFile) throws IOException {
        try (PDDocument document = PDDocument.load(pdfFile)) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }

    private AnalysisResult buildResult(File file, String text) {
        long sizeBytes = file.length();
        String readableSize = humanReadable(sizeBytes);

        int charCount = text.length();

        Matcher matcher = WORD_PATTERN.matcher(text);
        int wordCount = 0;
        String longest = "";
        int totalWordLength = 0;

        while (matcher.find()) {
            String w = matcher.group();
            wordCount++;
            totalWordLength += w.length();

            if (w.length() > longest.length()) {
                longest = w;
            }
        }

        double avgWordLength = wordCount == 0 ? 0.0 : (double) totalWordLength / wordCount;

        AnalysisResult result = new AnalysisResult();
        result.setFileName(file.getName());
        result.setFileSizeBytes(sizeBytes);
        result.setHumanReadableSize(readableSize);
        result.setCharCount(charCount);
        result.setWordCount(wordCount);
        result.setLongestWord(longest.isEmpty() ? "(none)" : longest);
        result.setAverageWordLength(Math.round(avgWordLength * 100.0) / 100.0);
        result.setSamplePreview(text.length() <= 800 ? text : text.substring(0, 800) + "...");

        return result;
    }

    private String getExtension(String name) {
        int idx = name.lastIndexOf(".");
        return (idx >= 0) ? name.substring(idx + 1) : "";
    }

    private String humanReadable(long bytes) {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.2f KB", bytes / 1024.0);
        return String.format("%.2f MB", bytes / (1024.0 * 1024));
    }
}
