package com.example.student_service.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "universities")
public class University {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String location;

    // 🔗 Relation One-to-Many avec Student
    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL)
    private List<Student> students;

    // Constructors
    public University() { }

    public University(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // Getters & Setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}
