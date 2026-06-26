package org.cfs.jpa04.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @ManyToMany(mappedBy = "courses", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("courses")
    Set<Student> students = new HashSet<>();
}
