package org.test.ss6_miniproject.mapped;

import org.springframework.stereotype.Component;
import org.test.ss6_miniproject.dto.CourseResponseDTO;
import org.test.ss6_miniproject.modal.Course;

@Component
public class CourseMapper {

    public Course toEntity(CourseResponseDTO dto) {
        Course course = new Course();
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setPrice(dto.getPrice());
        return course;
    }
    public CourseResponseDTO toResponseDTO(Course course) {
        return new CourseResponseDTO(
                course.getId(),
                course.getName(),
                course.getDescription(),
                course.getPrice(),
                course.getImageUrl()
        );
    }
}
