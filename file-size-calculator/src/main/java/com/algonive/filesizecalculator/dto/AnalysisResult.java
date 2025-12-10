package com.algonive.filesizecalculator.dto;

/**
 * Simple DTO that represents the analysis result returned to the client.
 * No complex collections or maps — only plain fields with getters and setters.
 */
public class AnalysisResult {

    private String fileName;
    private long fileSizeBytes;
    private String humanReadableSize;
    private int charCount;
    private int wordCount;
    private String longestWord;
    private double averageWordLength;
    private String samplePreview;

    public AnalysisResult() {
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public long getFileSizeBytes() {
        return fileSizeBytes;
    }

    public void setFileSizeBytes(long fileSizeBytes) {
        this.fileSizeBytes = fileSizeBytes;
    }

    public String getHumanReadableSize() {
        return humanReadableSize;
    }

    public void setHumanReadableSize(String humanReadableSize) {
        this.humanReadableSize = humanReadableSize;
    }

    public int getCharCount() {
        return charCount;
    }

    public void setCharCount(int charCount) {
        this.charCount = charCount;
    }

    public int getWordCount() {
        return wordCount;
    }

    public void setWordCount(int wordCount) {
        this.wordCount = wordCount;
    }

    public String getLongestWord() {
        return longestWord;
    }

    public void setLongestWord(String longestWord) {
        this.longestWord = longestWord;
    }

    public double getAverageWordLength() {
        return averageWordLength;
    }

    public void setAverageWordLength(double averageWordLength) {
        this.averageWordLength = averageWordLength;
    }

    public String getSamplePreview() {
        return samplePreview;
    }

    public void setSamplePreview(String samplePreview) {
        this.samplePreview = samplePreview;
    }
}
