package com.example.student_service.service;

import com.example.student_service.model.University;
import com.example.student_service.repository.UniversityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service pour la gestion des universités
 * Contient la logique métier pour les opérations sur les universités
 */
@Service
@Transactional
public class UniversityService {

    @Autowired
    private UniversityRepository universityRepository;

    // ➕ AJOUTER une nouvelle université
    public University addUniversity(University university) {
        // Vérifier si le nom d'université existe déjà
        if (universityRepository.existsByName(university.getName())) {
            throw new RuntimeException("Une université avec le nom '" + university.getName() + "' existe déjà");
        }
        
        return universityRepository.save(university);
    }

    // ✏️ METTRE À JOUR une université existante
    public University updateUniversity(Long id, University universityDetails) {
        University university = universityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Université non trouvée avec l'ID: " + id));

        // Vérifier si le nouveau nom est disponible (s'il a changé)
        if (!university.getName().equals(universityDetails.getName()) && 
            universityRepository.existsByName(universityDetails.getName())) {
            throw new RuntimeException("Une université avec le nom '" + universityDetails.getName() + "' existe déjà");
        }

        university.setName(universityDetails.getName());
        university.setLocation(universityDetails.getLocation());

        return universityRepository.save(university);
    }

    // 🗑️ SUPPRIMER une université
    public void deleteUniversity(Long id) {
        University university = universityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Université non trouvée avec l'ID: " + id));
        
        // Vérifier si l'université a des étudiants
        if (!university.getStudents().isEmpty()) {
            throw new RuntimeException("Impossible de supprimer l'université. Elle a encore des étudiants associés.");
        }
        
        universityRepository.delete(university);
    }

    // 📋 LISTER toutes les universités
    @Transactional(readOnly = true)
    public List<University> getAllUniversities() {
        return universityRepository.findAll();
    }

    // 🔍 RECHERCHER une université par ID
    @Transactional(readOnly = true)
    public Optional<University> getUniversityById(Long id) {
        return universityRepository.findById(id);
    }

    // 🔍 RECHERCHER une université par nom
    @Transactional(readOnly = true)
    public Optional<University> getUniversityByName(String name) {
        return universityRepository.findByName(name);
    }

    // 🔍 RECHERCHER des universités par nom (recherche partielle)
    @Transactional(readOnly = true)
    public List<University> findUniversitiesByName(String name) {
        return universityRepository.findByNameContainingIgnoreCase(name);
    }

    // 🔍 RECHERCHER des universités par localisation
    @Transactional(readOnly = true)
    public List<University> findUniversitiesByLocation(String location) {
        return universityRepository.findByLocationContainingIgnoreCase(location);
    }

    // 📊 OBTENIR les statistiques des étudiants par université
    @Transactional(readOnly = true)
    public List<Object[]> getStudentStatisticsByUniversity() {
        return universityRepository.countStudentsByUniversity();
    }

    // 📊 COMPTER le nombre total d'universités
    @Transactional(readOnly = true)
    public long getUniversityCount() {
        return universityRepository.count();
    }
}