package com.repodna.repodna_backend.controller;

import org.springframework.web.bind.annotation.*;

import com.repodna.repodna_backend.service.RepositoryService;
import com.repodna.repodna_backend.model.RepositoryProject;
import com.repodna.repodna_backend.dto.AnalysisResponseDTO;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/repositories")
public class RepositoryController {

    private final RepositoryService service;

    public RepositoryController(RepositoryService service) {
        this.service = service;
    }

    @PostMapping
    public RepositoryProject createRepository(@RequestBody RepositoryProject project) {
        return service.saveRepository(project);
    }

    @GetMapping("/analyze")
    public String analyzeRepo(@RequestParam String path) {

        int javaFiles = service.analyzeRepository(path);

        return "Total Java Files: " + javaFiles;
    }

    @GetMapping("/analyze/classes")
    public String analyzeClasses(@RequestParam String path) {

        int classes = service.analyzeClasses(path);

        return "Total Classes: " + classes;
    }

    @GetMapping("/analyze/methods")
    public String analyzeMethods(@RequestParam String path) {

        int methods = service.analyzeMethods(path);

        return "Total Methods: " + methods;
    }

    @GetMapping("/analyze/lines")
    public String analyzeLines(@RequestParam String path) {

        int lines = service.analyzeLines(path);

        return "Total Lines of Code: " + lines;
    }

    @GetMapping("/full-analysis")
    public AnalysisResponseDTO analyzeFull(@RequestParam String path) {

        return service.fullAnalysis(path);
    }
}