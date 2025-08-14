package org.example.project.repository;

import org.example.project.model.Graduant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GraduantRepository extends JpaRepository<Graduant, Long> {
}
