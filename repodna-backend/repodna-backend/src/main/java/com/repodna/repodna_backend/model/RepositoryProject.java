package com.repodna.repodna_backend.model;

import jakarta.persistence.*;

@Entity
public class RepositoryProject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String repoUrl;
    private String language;

    private int totalFiles;
    private int totalClasses;
    private int totalMethods;

    // getters and setters
}