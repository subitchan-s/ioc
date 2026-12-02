package com.morrow.learning.repository;

import com.morrow.learning.model.Course;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

	@EntityGraph(attributePaths = "lessons")
	Optional<Course> findWithLessonsById(Long id);
}