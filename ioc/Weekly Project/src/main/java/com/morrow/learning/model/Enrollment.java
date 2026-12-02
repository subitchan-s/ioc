package com.morrow.learning.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "enrollments")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    private String learnerName;
    private LocalDate enrolledAt;

    @ManyToMany
    @JoinTable(name = "completed_lessons",
            joinColumns = @JoinColumn(name = "enrollment_id"),
            inverseJoinColumns = @JoinColumn(name = "lesson_id"))
    private Set<Lesson> completedLessons = new HashSet<>();

    protected Enrollment() {
    }

    public Enrollment(Course course, String learnerName) {
        this.course = course;
        this.learnerName = learnerName;
        this.enrolledAt = LocalDate.now();
    }

    public Long getId() { return id; }
    public Course getCourse() { return course; }
    public String getLearnerName() { return learnerName; }
    public LocalDate getEnrolledAt() { return enrolledAt; }
    public Set<Lesson> getCompletedLessons() { return completedLessons; }
}