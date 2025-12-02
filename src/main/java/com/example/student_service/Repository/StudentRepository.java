package com.example.student_service.repository;

import com.example.student_service.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité Student
 * Fournit les opérations CRUD de base et des méthodes de recherche personnalisées
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // 🔍 Rechercher un étudiant par email
    Optional<Student> findByEmail(String email);

    // 🔍 Rechercher des étudiants par prénom
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);

    // 🔍 Rechercher des étudiants par nom
    List<Student> findByLastNameContainingIgnoreCase(String lastName);

    // 🔍 Rechercher des étudiants par université
    List<Student> findByUniversityId(Long universityId);

    // 🔍 Rechercher des étudiants par nom d'université
    @Query("SELECT s FROM Student s WHERE s.university.name = :universityName")
    List<Student> findByUniversityName(@Param("universityName") String universityName);

    // 🔍 Rechercher des étudiants par prénom ET nom
    List<Student> findByFirstNameAndLastName(String firstName, String lastName);

    // 📊 Récupérer tous les étudiants avec le nom de leur université (Projection)
    @Query("SELECT s.id, s.firstName, s.lastName, s.email, u.name as universityName FROM Student s JOIN s.university u")
    List<Object[]> getAllStudentsWithUniversity();

    // 📊 Récupérer les étudiants d'une université spécifique avec projection
    @Query("SELECT s.id, s.firstName, s.lastName, s.email, u.name as universityName FROM Student s JOIN s.university u WHERE u.name = :universityName")
    List<Object[]> findStudentsByUniversityWithProjection(@Param("universityName") String universityName);

    // 🔍 Vérifier si un email existe déjà
    boolean existsByEmail(String email);
}