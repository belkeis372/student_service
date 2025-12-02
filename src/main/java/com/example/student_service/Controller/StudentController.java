package com.example.student_service.controller;

import com.example.student_service.model.Student;
import com.example.student_service.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Contrôleur REST pour la gestion des étudiants
 * Expose les endpoints API pour les opérations CRUD sur les étudiants
 */
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*") // 🔗 Autoriser les requêtes cross-origin
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ➕ CREATE - Ajouter un nouvel étudiant
    @PostMapping("/add/{universityId}")
    public ResponseEntity<?> addStudent(@RequestBody Student student, @PathVariable Long universityId) {
        try {
            Student savedStudent = studentService.addStudent(student, universityId);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }

    // ✏️ UPDATE - Mettre à jour un étudiant existant
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        try {
            Student updatedStudent = studentService.updateStudent(id, student);
            return ResponseEntity.ok(updatedStudent);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }

    // 🗑️ DELETE - Supprimer un étudiant
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.ok("Étudiant supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }

    // 📋 READ - Récupérer tous les étudiants
    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // 🔍 READ - Récupérer un étudiant par ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        return student.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    // 🔍 SEARCH - Rechercher des étudiants par nom
    @GetMapping("/search/name")
    public ResponseEntity<List<Student>> findStudentsByName(@RequestParam String name) {
        List<Student> students = studentService.findStudentsByName(name);
        return ResponseEntity.ok(students);
    }

    // 🔍 SEARCH - Rechercher des étudiants par université
    @GetMapping("/search/university/{universityId}")
    public ResponseEntity<List<Student>> findStudentsByUniversity(@PathVariable Long universityId) {
        List<Student> students = studentService.findStudentsByUniversity(universityId);
        return ResponseEntity.ok(students);
    }

    // 🔍 SEARCH - Rechercher des étudiants par nom d'université
    @GetMapping("/search/university-name")
    public ResponseEntity<List<Student>> findStudentsByUniversityName(@RequestParam String universityName) {
        List<Student> students = studentService.findStudentsByUniversityName(universityName);
        return ResponseEntity.ok(students);
    }

    // 📊 READ - Récupérer tous les étudiants avec informations de l'université
    @GetMapping("/all-with-university")
    public ResponseEntity<List<Object[]>> getAllStudentsWithUniversity() {
        List<Object[]> students = studentService.getAllStudentsWithUniversity();
        return ResponseEntity.ok(students);
    }

    // 🔗 UPDATE - Associer un étudiant à une université
    @PutMapping("/{studentId}/assign-university/{universityId}")
    public ResponseEntity<?> assignStudentToUniversity(@PathVariable Long studentId, @PathVariable Long universityId) {
        try {
            Student student = studentService.assignStudentToUniversity(studentId, universityId);
            return ResponseEntity.ok(student);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }
}