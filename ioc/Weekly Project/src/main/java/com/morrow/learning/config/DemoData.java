package com.morrow.learning.config;

import com.morrow.learning.model.Course;
import com.morrow.learning.model.Enrollment;
import com.morrow.learning.model.Lesson;
import com.morrow.learning.repository.CourseRepository;
import com.morrow.learning.repository.EnrollmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DemoData {

    @Bean
    CommandLineRunner seedCourses(CourseRepository courseRepository, EnrollmentRepository enrollmentRepository) {
        return args -> {
            if (courseRepository.count() > 0) {
                return;
            }

            List<Course> courses = List.of(
                    course("Design systems that scale", "Design", "Maya Chen", "Intermediate", 6, 4.9,
                            "Build a visual language your whole team can use.",
                            "Turn scattered UI decisions into a calm, consistent system. You will define foundations, build reusable components, and document decisions so a team can move faster without losing craft.", "design",
                            "The system mindset", "Tokens with intention", "Components that flex", "Documentation people use"),
                    course("Java, from first line to API", "Technology", "Andre Wallace", "Beginner", 9, 4.8,
                            "A friendly path from core Java to your first REST service.",
                            "Learn modern Java through small, useful projects. Start with the language, then shape your knowledge into a dependable REST API with validation and clear boundaries.", "technology",
                            "Meet the language", "Objects and useful abstractions", "Collections in practice", "Your first REST endpoint"),
                    course("Better briefs, better brands", "Creative", "Priya Kapoor", "All levels", 4, 4.9,
                            "Find the sharp idea hiding inside a messy brief.",
                            "A practical creative process for asking better questions, finding a distinct point of view, and presenting work with clarity and confidence.", "creative",
                            "Read between the lines", "Find the point of view", "Make the idea tangible", "Present with confidence"),
                    course("Make your money make sense", "Business", "Sam Rivera", "Beginner", 5, 4.7,
                            "Build a simple personal budget that works in real life.",
                            "Get a clearer view of your money without complicated spreadsheets. Set priorities, create flexible habits, and make a plan that can handle ordinary life.", "business",
                            "Know your numbers", "Build a flexible budget", "Plan for the unexpected", "Review and adjust"),
                    course("Data stories for decision makers", "Data", "Aisha Okafor", "Intermediate", 7, 4.8,
                            "Turn analysis into a story people can act on.",
                            "Choose the right evidence, design a readable narrative, and present an honest recommendation that helps a team make its next decision.", "data",
                            "Start with the decision", "Choose the right evidence", "Shape the narrative", "Present the next step"),
                    course("A softer start to mindfulness", "Wellbeing", "Noah Williams", "All levels", 3, 4.9,
                            "Small guided practices for a steadier, quieter day.",
                            "Explore short, approachable practices in attention and reflection. Make room for a few minutes of steadiness without turning mindfulness into another thing to perfect.", "wellbeing",
                            "Arrive where you are", "A three-minute reset", "Attention in motion", "Make a small ritual")
            );

            List<Course> savedCourses = courseRepository.saveAll(courses);
            Course firstCourse = savedCourses.getFirst();
            Enrollment enrollment = new Enrollment(firstCourse, "Alex Morgan");
            Lesson firstLesson = firstCourse.getLessons().getFirst();
            enrollment.getCompletedLessons().add(firstLesson);
            enrollmentRepository.save(enrollment);
        };
    }

    private Course course(String title, String category, String instructor, String level, int durationHours,
                          double rating, String summary, String description, String accent, String... lessons) {
        Course course = new Course(title, category, instructor, level, durationHours, rating,
                summary, description, accent);
        int position = 1;
        for (String lessonTitle : lessons) {
            course.addLesson(lessonTitle, position++, 12 + position * 2,
                    "Explore " + lessonTitle.toLowerCase() + " through a short lesson and one practical exercise. "
                            + "By the end, you will have a clear next step to try in your own work.");
        }
        return course;
    }
}