package org.test.ss6_miniproject.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseDTO {
    private Long id;
    @NotBlank(message = "Ten khoa hoc khong duoc de trong")
    private String name;

    private String description;

    @NotNull(message = "Gia khoa hoc khong duoc de trong")
    @Positive(message = "Gia khoa hoc phai lon hon 0")
    private Double price;
    private String imageUrl;
}
