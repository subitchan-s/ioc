package com.morrow.learning.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String category;
    private String instructor;
    private String level;
    private int durationHours;
    private double rating;
    private String summary;
    private String description;
    private String accent;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<Lesson> lessons = new ArrayList<>();

    protected Course() {
    }

    public Course(String title, String category, String instructor, String level, int durationHours,
                  double rating, String summary, String description, String accent) {
        this.title = title;
        this.category = category;
        this.instructor = instructor;
        this.level = level;
        this.durationHours = durationHours;
        this.rating = rating;
        this.summary = summary;
        this.description = description;
        this.accent = accent;
    }

    public void addLesson(String title, int position, int durationMinutes, String content) {
        lessons.add(new Lesson(this, title, position, durationMinutes, content));
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getInstructor() { return instructor; }
    public String getLevel() { return level; }
    public int getDurationHours() { return durationHours; }
    public double getRating() { return rating; }
    public String getSummary() { return summary; }
    public String getDescription() { return description; }
    public String getAccent() { return accent; }
    public List<Lesson> getLessons() { return lessons; }
}