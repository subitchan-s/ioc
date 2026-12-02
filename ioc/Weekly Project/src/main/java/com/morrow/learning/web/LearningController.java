package com.morrow.learning.web;

import com.morrow.learning.model.Course;
import com.morrow.learning.model.Enrollment;
import com.morrow.learning.model.Lesson;
import com.morrow.learning.service.LearningService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Controller
public class LearningController {

    private final LearningService learningService;

    public LearningController(LearningService learningService) {
        this.learningService = learningService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        List<Enrollment> enrollments = learningService.getEnrollments();
        Enrollment current = enrollments.isEmpty() ? null : enrollments.getFirst();
        model.addAttribute("featuredCourses", learningService.searchCourses("", "").stream().limit(3).toList());
        model.addAttribute("currentEnrollment", current);
        model.addAttribute("progress", learningService.getProgressPercent(current));
        model.addAttribute("enrolledCount", enrollments.size());
        return "dashboard";
    }

    @GetMapping("/courses")
    public String courses(@RequestParam(defaultValue = "") String q,
                          @RequestParam(defaultValue = "") String category, Model model) {
        model.addAttribute("courses", learningService.searchCourses(q, category));
        model.addAttribute("categories", learningService.getCategories());
        model.addAttribute("q", q);
        model.addAttribute("selectedCategory", category);
        return "courses";
    }

    @GetMapping("/courses/{courseId}")
    public String courseDetails(@PathVariable Long courseId, Model model) {
        Course course = learningService.getCourse(courseId);
        Enrollment enrollment = learningService.getEnrollment(courseId).orElse(null);
        addCourseModel(model, course, enrollment);
        return "course-details";
    }

    @PostMapping("/courses/{courseId}/enroll")
    public String enroll(@PathVariable Long courseId) {
        learningService.enroll(courseId);
        return "redirect:/courses/" + courseId + "/learn";
    }

    @GetMapping("/courses/{courseId}/learn")
    public String learn(@PathVariable Long courseId, @RequestParam(required = false) Long lessonId, Model model) {
        Course course = learningService.getCourse(courseId);
        Enrollment enrollment = learningService.getEnrollment(courseId).orElse(null);
        if (enrollment == null) {
            return "redirect:/courses/" + courseId;
        }
        addCourseModel(model, course, enrollment);
        Set<Long> completedLessonIds = learningService.getCompletedLessonIds(enrollment);
        Lesson activeLesson = lessonId == null
                ? course.getLessons().stream()
                        .filter(lesson -> !completedLessonIds.contains(lesson.getId()))
                        .findFirst()
                        .orElse(course.getLessons().get(course.getLessons().size() - 1))
                : course.getLessons().stream()
                        .filter(lesson -> lesson.getId().equals(lessonId))
                        .findFirst()
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("activeLesson", activeLesson);
        return "learn";
    }

    @PostMapping("/courses/{courseId}/lessons/{lessonId}/complete")
    public String completeLesson(@PathVariable Long courseId, @PathVariable Long lessonId,
                                 RedirectAttributes redirectAttributes) {
        learningService.completeLesson(courseId, lessonId);
        redirectAttributes.addFlashAttribute("notice", "Lesson marked complete. Nice work.");
        return "redirect:/courses/" + courseId + "/learn";
    }

    @GetMapping("/instructor")
    public String instructor(Model model) {
        model.addAttribute("courses", learningService.searchCourses("", ""));
        return "instructor";
    }

    @PostMapping("/instructor/courses")
    public String createCourse(@RequestParam String title,
                               @RequestParam String category,
                               @RequestParam String instructor,
                               @RequestParam String level,
                               @RequestParam int durationHours,
                               @RequestParam String summary,
                               @RequestParam String description,
                               @RequestParam String lessonTitles,
                               RedirectAttributes redirectAttributes) {
        Course course = learningService.createCourse(title, category, instructor, level,
                durationHours, summary, description, lessonTitles);
        redirectAttributes.addFlashAttribute("notice", "Course published to your catalog.");
        return "redirect:/courses/" + course.getId();
    }

    private void addCourseModel(Model model, Course course, Enrollment enrollment) {
        Set<Long> completedLessonIds = learningService.getCompletedLessonIds(enrollment);
        model.addAttribute("course", course);
        model.addAttribute("enrollment", enrollment);
        model.addAttribute("enrolled", enrollment != null);
        model.addAttribute("completedLessonIds", completedLessonIds);
        model.addAttribute("progress", learningService.getProgressPercent(enrollment));
        model.addAttribute("completedCount", completedLessonIds.size());
    }
}