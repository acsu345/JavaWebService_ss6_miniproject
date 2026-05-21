package org.test.ss6_miniproject.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.multipart.MultipartFile;
import org.test.ss6_miniproject.ResourceNotFoundException;
import org.test.ss6_miniproject.service.CourseService;
import org.test.ss6_miniproject.dto.CourseResponseDTO;
import org.test.ss6_miniproject.modal.Course;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<Course> createCourse(@Valid @RequestBody CourseResponseDTO requestDTO) {
        Course createdCourse = courseService.createCourse(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCourse);
    }
    @GetMapping
    public ResponseEntity<Page<Course>> findAllPage(@PageableDefault(size = 5,page = 0,sort = "id") Pageable pageable){
        return ResponseEntity.ok(courseService.findAllPage(pageable));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Course> findById(@PathVariable Long id){
        Course course = courseService.findById(id);
        if(course == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(course);
    }
    @DeleteMapping("/{id}/image")
    public ResponseEntity<Void> deleteCourseImage(@PathVariable Long id) {
        try {
            courseService.deleteCourseImage(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseResponseDTO requestDTO) {
        CourseResponseDTO updatedCourse = courseService.updateCourse(id, requestDTO);
        return ResponseEntity.ok(updatedCourse);
    }
    @PostMapping("/{id}/upload-image")
    public ResponseEntity<CourseResponseDTO> uploadImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file
    ) {
        return ResponseEntity.ok(
                courseService.uploadImage(id, file)
        );
    }
    @PatchMapping("/{id}")
    public ResponseEntity<?> editCourse(@PathVariable Long id, @RequestBody CourseResponseDTO courseRequestDTO) {
        return courseService.editCourse(id, courseRequestDTO);
    }
}
