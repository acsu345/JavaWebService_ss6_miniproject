package org.test.ss6_miniproject.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import org.test.ss6_miniproject.dto.CourseResponseDTO;
import org.test.ss6_miniproject.modal.Course;

import java.io.IOException;

public interface CourseService {
    Course createCourse(CourseResponseDTO requestDTO);
    Page<Course> findAllPage(Pageable pageable);
    Course findById(Long id);
    CourseResponseDTO updateCourse(Long id, CourseResponseDTO requestDTO);
    CourseResponseDTO uploadImage(Long id, MultipartFile file);
    void deleteCourseImage(Long id) throws IOException;
    ResponseEntity<?> editCourse(Long id, CourseResponseDTO courseRequestDTO);
}
