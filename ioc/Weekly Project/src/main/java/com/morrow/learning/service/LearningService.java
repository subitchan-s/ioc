package com.morrow.learning.service;

import com.morrow.learning.model.Course;
import com.morrow.learning.model.Enrollment;
import com.morrow.learning.model.Lesson;
import com.morrow.learning.repository.CourseRepository;
import com.morrow.learning.repository.EnrollmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

@Service
public class LearningService {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public LearningService(CourseRepository courseRepository, EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Course> searchCourses(String query, String category) {
        String normalizedQuery = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        String normalizedCategory = category == null ? "" : category.trim();
        return courseRepository.findAll().stream()
                .filter(course -> normalizedQuery.isEmpty()
                        || course.getTitle().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                        || course.getInstructor().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                        || course.getSummary().toLowerCase(Locale.ROOT).contains(normalizedQuery))
                .filter(course -> normalizedCategory.isEmpty()
                        || course.getCategory().equalsIgnoreCase(normalizedCategory))
                .toList();
    }

    public List<String> getCategories() {
        return new TreeSet<>(courseRepository.findAll().stream()
                .map(Course::getCategory)
                .collect(Collectors.toSet())).stream().toList();
    }

    public Course getCourse(Long courseId) {
        return courseRepository.findWithLessonsById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public List<Enrollment> getEnrollments() {
        return enrollmentRepository.findAllByOrderByEnrolledAtDesc();
    }

    public Optional<Enrollment> getEnrollment(Long courseId) {
        return enrollmentRepository.findByCourse_Id(courseId);
    }

    public Enrollment enroll(Long courseId) {
        return enrollmentRepository.findByCourse_Id(courseId)
                .orElseGet(() -> enrollmentRepository.save(new Enrollment(getCourse(courseId), "Alex Morgan")));
    }

    @Transactional
    public void completeLesson(Long courseId, Long lessonId) {
        Enrollment enrollment = enrollmentRepository.findByCourse_Id(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN));
        Lesson lesson = enrollment.getCourse().getLessons().stream()
                .filter(candidate -> candidate.getId().equals(lessonId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        enrollment.getCompletedLessons().add(lesson);
        enrollmentRepository.save(enrollment);
    }

    public Set<Long> getCompletedLessonIds(Enrollment enrollment) {
        return enrollment == null ? Set.of() : enrollment.getCompletedLessons().stream()
                .map(Lesson::getId)
                .collect(Collectors.toSet());
    }

    public int getProgressPercent(Enrollment enrollment) {
        if (enrollment == null || enrollment.getCourse().getLessons().isEmpty()) {
            return 0;
        }
        return (int) Math.round(enrollment.getCompletedLessons().size() * 100.0
                / enrollment.getCourse().getLessons().size());
    }

    public Course createCourse(String title, String category, String instructor, String level,
                               int durationHours, String summary, String description, String lessonTitles) {
        Course course = new Course(title.trim(), category.trim(), instructor.trim(), level,
                durationHours, 0.0, summary.trim(), description.trim(), accentFor(category));
        String[] titles = lessonTitles == null ? new String[0] : lessonTitles.split("\\R");
        int position = 1;
        for (String lessonTitle : titles) {
            if (!lessonTitle.isBlank()) {
                course.addLesson(lessonTitle.trim(), position++, 12,
                        "In this lesson, " + lessonTitle.trim().toLowerCase(Locale.ROOT)
                                + " is broken into a practical sequence you can apply right away.");
            }
        }
        if (course.getLessons().isEmpty()) {
            course.addLesson("Start here", 1, 10,
                    "Introduce the key ideas, then put them into practice with a short exercise.");
        }
        return courseRepository.save(course);
    }

    private String accentFor(String category) {
        return switch (category.toLowerCase(Locale.ROOT)) {
            case "design" -> "design";
            case "technology" -> "technology";
            case "business" -> "business";
            case "creative" -> "creative";
            case "wellbeing" -> "wellbeing";
            default -> "data";
        };
    }
}