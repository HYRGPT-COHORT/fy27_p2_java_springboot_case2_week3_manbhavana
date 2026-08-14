
package com.example.projectservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projectservice.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Optional<Project> findByProjectNameIgnoreCase(String projectName);

    List<Project> findByProjectOwnerId(Long projectOwnerId);

    boolean existsByProjectNameIgnoreCase(String projectName);
}
