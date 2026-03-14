package com.repodna.repodna_backend.dto;

public class AnalysisResponseDTO {

    private int javaFiles;
    private int classes;
    private int methods;
    private int linesOfCode;
    private int healthScore;

    public AnalysisResponseDTO(int javaFiles, int classes, int methods, int linesOfCode, int healthScore) {
        this.javaFiles = javaFiles;
        this.classes = classes;
        this.methods = methods;
        this.linesOfCode = linesOfCode;
        this.healthScore = healthScore;
    }

    public int getJavaFiles() {
        return javaFiles;
    }

    public int getClasses() {
        return classes;
    }

    public int getMethods() {
        return methods;
    }

    public int getLinesOfCode() {
        return linesOfCode;
    }

    public int getHealthScore() {
        return healthScore;
    }
}