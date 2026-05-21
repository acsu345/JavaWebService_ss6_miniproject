package org.test.ss6_miniproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.test.ss6_miniproject.modal.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
