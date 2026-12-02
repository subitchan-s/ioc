package com.morrow.learning.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "lessons")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    private String title;
    private int position;
    private int durationMinutes;
    private String content;

    protected Lesson() {
    }

    public Lesson(Course course, String title, int position, int durationMinutes, String content) {
        this.course = course;
        this.title = title;
        this.position = position;
        this.durationMinutes = durationMinutes;
        this.content = content;
    }

    public Long getId() { return id; }
    public Course getCourse() { return course; }
    public String getTitle() { return title; }
    public int getPosition() { return position; }
    public int getDurationMinutes() { return durationMinutes; }
    public String getContent() { return content; }
}