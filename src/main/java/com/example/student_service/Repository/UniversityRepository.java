package com.example.student_service.repository;

import com.example.student_service.model.University;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité University
 * Fournit les opérations CRUD de base et des méthodes de recherche personnalisées
 */
@Repository
public interface UniversityRepository extends JpaRepository<University, Long> {

    // 🔍 Rechercher une université par nom exact
    Optional<University> findByName(String name);

    // 🔍 Rechercher des universités par nom (recherche partielle, insensible à la casse)
    List<University> findByNameContainingIgnoreCase(String name);

    // 🔍 Rechercher des universités par localisation
    List<University> findByLocationContainingIgnoreCase(String location);

    // 🔍 Rechercher une université par nom et localisation exact
    Optional<University> findByNameAndLocation(String name, String location);

    // 📊 Compter le nombre d'étudiants par université
    @Query("SELECT u.name, COUNT(s) FROM University u LEFT JOIN u.students s GROUP BY u.id, u.name")
    List<Object[]> countStudentsByUniversity();

    // 🔍 Vérifier si une université existe par nom
    boolean existsByName(String name);
}
