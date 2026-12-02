package com.morrow.learning.repository;

import com.morrow.learning.model.Enrollment;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    @EntityGraph(attributePaths = {"course", "course.lessons", "completedLessons"})
    Optional<Enrollment> findByCourse_Id(Long courseId);

    @EntityGraph(attributePaths = {"course", "course.lessons", "completedLessons"})
    List<Enrollment> findAllByOrderByEnrolledAtDesc();
}