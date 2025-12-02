package com.example.student_service.controller;

import com.example.student_service.model.University;
import com.example.student_service.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Contrôleur REST pour la gestion des universités
 * Expose les endpoints API pour les opérations CRUD sur les universités
 */
@RestController
@RequestMapping("/api/universities")
@CrossOrigin(origins = "*") // 🔗 Autoriser les requêtes cross-origin
public class UniversityController {

    @Autowired
    private UniversityService universityService;

    // ➕ CREATE - Ajouter une nouvelle université
    @PostMapping("/add")
    public ResponseEntity<?> addUniversity(@RequestBody University university) {
        try {
            University savedUniversity = universityService.addUniversity(university);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedUniversity);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }

    // ✏️ UPDATE - Mettre à jour une université existante
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUniversity(@PathVariable Long id, @RequestBody University university) {
        try {
            University updatedUniversity = universityService.updateUniversity(id, university);
            return ResponseEntity.ok(updatedUniversity);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }

    // 🗑️ DELETE - Supprimer une université
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUniversity(@PathVariable Long id) {
        try {
            universityService.deleteUniversity(id);
            return ResponseEntity.ok("Université supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }

    // 📋 READ - Récupérer toutes les universités
    @GetMapping("/all")
    public ResponseEntity<List<University>> getAllUniversities() {
        List<University> universities = universityService.getAllUniversities();
        return ResponseEntity.ok(universities);
    }

    // 🔍 READ - Récupérer une université par ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getUniversityById(@PathVariable Long id) {
        Optional<University> university = universityService.getUniversityById(id);
        return university.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }

    // 🔍 SEARCH - Rechercher une université par nom exact
    @GetMapping("/search/name-exact")
    public ResponseEntity<?> getUniversityByName(@RequestParam String name) {
        Optional<University> university = universityService.getUniversityByName(name);
        return university.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }

    // 🔍 SEARCH - Rechercher des universités par nom (recherche partielle)
    @GetMapping("/search/name")
    public ResponseEntity<List<University>> findUniversitiesByName(@RequestParam String name) {
        List<University> universities = universityService.findUniversitiesByName(name);
        return ResponseEntity.ok(universities);
    }

    // 🔍 SEARCH - Rechercher des universités par localisation
    @GetMapping("/search/location")
    public ResponseEntity<List<University>> findUniversitiesByLocation(@RequestParam String location) {
        List<University> universities = universityService.findUniversitiesByLocation(location);
        return ResponseEntity.ok(universities);
    }

    // 📊 STATISTICS - Obtenir les statistiques des étudiants par université
    @GetMapping("/statistics/students")
    public ResponseEntity<List<Object[]>> getStudentStatistics() {
        List<Object[]> statistics = universityService.getStudentStatisticsByUniversity();
        return ResponseEntity.ok(statistics);
    }

    // 📊 STATISTICS - Compter le nombre total d'universités
    @GetMapping("/count")
    public ResponseEntity<Long> getUniversityCount() {
        long count = universityService.getUniversityCount();
        return ResponseEntity.ok(count);
    }
}