package org.example.project.controller;

import org.example.project.model.Graduant;
import org.example.project.repository.GraduantRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/graduants")
public class GraduandController {

    private final GraduantRepository graduantRepository;

    public GraduandController(GraduantRepository graduantRepository) {
        this.graduantRepository = graduantRepository;
    }

    @GetMapping
    public List<Graduant> getAllGraduants() {
        return graduantRepository.findAll();
    }

    @PostMapping
    public Graduant createGraduant(@RequestBody Graduant graduant) {
        return graduantRepository.save(graduant);
    }

    @GetMapping("/{id}")
    public Graduant getGraduantById(@PathVariable Long id) {
        return graduantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Graduant not found"));
    }

    @PutMapping("/{id}")
    public Graduant updateGraduant(@PathVariable Long id, @RequestBody Graduant graduantDetails) {
        Graduant graduant = graduantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Graduant not found"));
        graduant.setFullName(graduantDetails.getFullName());
        graduant.setEmail(graduantDetails.getEmail());
        graduant.setGraduationYear(graduantDetails.getGraduationYear());
        return graduantRepository.save(graduant);
    }

    @DeleteMapping("/{id}")
    public void deleteGraduant(@PathVariable Long id) {
        graduantRepository.deleteById(id);
    }
}
