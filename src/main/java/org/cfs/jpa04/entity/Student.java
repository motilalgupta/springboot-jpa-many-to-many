package org.cfs.jpa04.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name="student_course",
            joinColumns = @JoinColumn(name="student_id"), inverseJoinColumns = @JoinColumn(name="course_id")
    )

    @JsonIgnoreProperties("students")
    Set<Course> courses = new HashSet<>();
}
