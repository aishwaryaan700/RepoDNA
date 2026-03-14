package com.repodna.repodna_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.repodna.repodna_backend.model.RepositoryProject;

public interface RepositoryProjectRepository extends JpaRepository<RepositoryProject, Long> {

}