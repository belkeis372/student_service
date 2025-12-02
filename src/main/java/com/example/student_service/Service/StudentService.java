package com.example.student_service.service;

import com.example.student_service.model.Student;
import com.example.student_service.model.University;
import com.example.student_service.repository.StudentRepository;
import com.example.student_service.repository.UniversityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service pour la gestion des étudiants
 * Contient la logique métier pour les opérations sur les étudiants
 */
@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UniversityRepository universityRepository;

    // ➕ AJOUTER un nouvel étudiant
    public Student addStudent(Student student, Long universityId) {
        // Vérifier si l'université existe
        University university = universityRepository.findById(universityId)
                .orElseThrow(() -> new RuntimeException("Université non trouvée avec l'ID: " + universityId));

        // Vérifier si l'email est déjà utilisé
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("L'email " + student.getEmail() + " est déjà utilisé");
        }

        // Associer l'étudiant à l'université
        student.setUniversity(university);
        
        return studentRepository.save(student);
    }

    // ✏️ METTRE À JOUR un étudiant existant
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'ID: " + id));

        // Vérifier si le nouvel email est disponible (s'il a changé)
        if (!student.getEmail().equals(studentDetails.getEmail()) && 
            studentRepository.existsByEmail(studentDetails.getEmail())) {
            throw new RuntimeException("L'email " + studentDetails.getEmail() + " est déjà utilisé");
        }

        // Mettre à jour les champs
        student.setFirstName(studentDetails.getFirstName());
        student.setLastName(studentDetails.getLastName());
        student.setEmail(studentDetails.getEmail());

        return studentRepository.save(student);
    }

    // 🗑️ SUPPRIMER un étudiant
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'ID: " + id));
        
        studentRepository.delete(student);
    }

    // 📋 LISTER tous les étudiants
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 🔍 RECHERCHER un étudiant par ID
    @Transactional(readOnly = true)
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // 🔍 RECHERCHER des étudiants par nom
    @Transactional(readOnly = true)
    public List<Student> findStudentsByName(String name) {
        // Recherche par prénom OU nom
        List<Student> byFirstName = studentRepository.findByFirstNameContainingIgnoreCase(name);
        List<Student> byLastName = studentRepository.findByLastNameContainingIgnoreCase(name);
        
        // Fusionner les résultats (éviter les doublons)
        byFirstName.addAll(byLastName.stream()
                .filter(student -> !byFirstName.contains(student))
                .toList());
        
        return byFirstName;
    }

    // 🔍 RECHERCHER des étudiants par université
    @Transactional(readOnly = true)
    public List<Student> findStudentsByUniversity(Long universityId) {
        return studentRepository.findByUniversityId(universityId);
    }

    // 🔍 RECHERCHER des étudiants par nom d'université
    @Transactional(readOnly = true)
    public List<Student> findStudentsByUniversityName(String universityName) {
        return studentRepository.findByUniversityName(universityName);
    }

    // 📊 RÉCUPÉRER tous les étudiants avec informations de l'université
    @Transactional(readOnly = true)
    public List<Object[]> getAllStudentsWithUniversity() {
        return studentRepository.getAllStudentsWithUniversity();
    }

    // 📊 RÉCUPÉRER les étudiants d'une université spécifique avec projection
    @Transactional(readOnly = true)
    public List<Object[]> findStudentsByUniversityWithProjection(String universityName) {
        return studentRepository.findStudentsByUniversityWithProjection(universityName);
    }

    // 🔍 ASSOCIER un étudiant à une université
    public Student assignStudentToUniversity(Long studentId, Long universityId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'ID: " + studentId));
        
        University university = universityRepository.findById(universityId)
                .orElseThrow(() -> new RuntimeException("Université non trouvée avec l'ID: " + universityId));

        student.setUniversity(university);
        return studentRepository.save(student);
    }
}