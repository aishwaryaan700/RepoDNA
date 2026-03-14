package com.repodna.repodna_backend.service;

import org.springframework.stereotype.Service;

import com.repodna.repodna_backend.model.RepositoryProject;
import com.repodna.repodna_backend.repository.RepositoryProjectRepository;
import com.repodna.repodna_backend.analyzer.CodeAnalyzer;
import com.repodna.repodna_backend.dto.AnalysisResponseDTO;

import java.io.File;

@Service
public class RepositoryService {

    private final RepositoryProjectRepository repository;

    public RepositoryService(RepositoryProjectRepository repository) {
        this.repository = repository;
    }

    public RepositoryProject saveRepository(RepositoryProject project) {
        return repository.save(project);
    }

    public int analyzeRepository(String path) {
        CodeAnalyzer analyzer = new CodeAnalyzer();
        File folder = new File(path);
        return analyzer.countJavaFiles(folder);
    }

    public int analyzeClasses(String path) {
        CodeAnalyzer analyzer = new CodeAnalyzer();
        File folder = new File(path);
        return analyzer.countClasses(folder);
    }

    public int analyzeMethods(String path) {
        CodeAnalyzer analyzer = new CodeAnalyzer();
        File folder = new File(path);
        return analyzer.countMethods(folder);
    }

    public int analyzeLines(String path) {
        CodeAnalyzer analyzer = new CodeAnalyzer();
        File folder = new File(path);
        return analyzer.countLinesOfCode(folder);
    }

    public AnalysisResponseDTO fullAnalysis(String path) {

        CodeAnalyzer analyzer = new CodeAnalyzer();
        File folder = new File(path);

        int files = analyzer.countJavaFiles(folder);
        int classes = analyzer.countClasses(folder);
        int methods = analyzer.countMethods(folder);
        int lines = analyzer.countLinesOfCode(folder);

        int healthScore = 100 - (methods / 5);

        if (healthScore < 0) {
            healthScore = 0;
        }

        return new AnalysisResponseDTO(files, classes, methods, lines, healthScore);
    }
}