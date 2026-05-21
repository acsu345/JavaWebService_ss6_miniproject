package org.test.ss6_miniproject.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.test.ss6_miniproject.ResourceNotFoundException;
import org.test.ss6_miniproject.mapped.CourseMapper;
import org.test.ss6_miniproject.modal.Course;
import org.test.ss6_miniproject.repository.CourseRepository;
import org.test.ss6_miniproject.dto.CourseResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.test.ss6_miniproject.service.CourseService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final FileStorageServiceImpl fileStorageService;
    private final CourseRepository courseRepository;
    private CourseMapper courseMapper;
    @Override
    public Course createCourse(CourseResponseDTO requestDTO) {
        Course course = Course.builder()
                .name(requestDTO.getName())
                .description(requestDTO.getDescription())
                .price(requestDTO.getPrice())
                .imageUrl(null)
                .build();

        return courseRepository.save(course);
    }
    public Page<Course> findAllPage(Pageable pageable){
        return courseRepository.findAll(pageable);
    }
    public Course findById(Long id){
        return courseRepository.findById(id).orElse(null);
    }

    @Override
    public CourseResponseDTO updateCourse(Long id, CourseResponseDTO requestDTO) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));
        course.setName(requestDTO.getName());
        course.setDescription(requestDTO.getDescription());
        course.setPrice(requestDTO.getPrice());
        Course saved = courseRepository.save(course);
        CourseResponseDTO responseDTO = new CourseResponseDTO();
        responseDTO.setName(saved.getName());
        responseDTO.setDescription(saved.getDescription());
        responseDTO.setPrice(saved.getPrice());
        return responseDTO;
    }
    @Transactional
    public void deleteCourseImage(Long id) throws IOException {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        if (course.getImageUrl() == null || course.getImageUrl().isEmpty()) {
            throw new RuntimeException("Course does not have an image to delete");
        }
        fileStorageService.deleteFile(course.getImageUrl());
        course.setImageUrl(null);
        courseRepository.save(course);
    }
    @Override
    public CourseResponseDTO uploadImage(Long id, MultipartFile file) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }

        String contentType = file.getContentType();
        if (contentType == null ||
                (!contentType.equals("image/png")
                        && !contentType.equals("image/jpeg")
                        && !contentType.equals("image/jpg"))) {
            throw new RuntimeException("Only PNG, JPG, JPEG files are allowed");
        }
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path uploadPath = Paths.get("uploads/courses");

        try {
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Files.copy(
                    file.getInputStream(),
                    uploadPath.resolve(fileName),
                    StandardCopyOption.REPLACE_EXISTING
            );
        } catch (IOException e) {
            throw new RuntimeException("Upload image failed");
        }
        course.setImageUrl("/uploads/courses/" + fileName);
        Course savedCourse = courseRepository.save(course);
        return courseMapper.toResponseDTO(savedCourse);
    }
    public ResponseEntity<?> editCourse(Long id, CourseResponseDTO courseRequestDTO) {
        Optional<Course> courseOptional = courseRepository.findById(id);

        if (courseOptional.isEmpty()) {
            return new ResponseEntity<>("Không tìm thấy khóa học có id = " + id, HttpStatus.NOT_FOUND);
        }

        Course course = courseOptional.get();
        if (courseRequestDTO.getName() != null && !courseRequestDTO.getName().trim().isEmpty()) {
            course.setName(courseRequestDTO.getName());
        }
        if (courseRequestDTO.getDescription() != null) {
            course.setDescription(courseRequestDTO.getDescription());
        }
        if (courseRequestDTO.getPrice() != null) {
            if (courseRequestDTO.getPrice() <= 0) {
                return new ResponseEntity<>("Giá khóa học phải lớn hơn 0", HttpStatus.BAD_REQUEST);
            }
            course.setPrice(courseRequestDTO.getPrice());
        }
        Course updatedCourse = courseRepository.save(course);
        return new ResponseEntity<>(updatedCourse, HttpStatus.OK);
    }
}
