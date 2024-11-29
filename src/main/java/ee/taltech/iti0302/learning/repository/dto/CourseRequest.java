package ee.taltech.iti0302.learning.repository.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequest {

    @Schema(description = "The name of the course", example = "Introduction to Programming")
    @NotBlank(message = "Course name cannot be blank")
    private String name;

    @Schema(description = "A short description of the course", example = "This course covers the basics of programming in Java.")
    @NotBlank(message = "Course description cannot be blank")
    private String description;

    @Schema(description = "The category of the course", example = "Computer Science")
    @NotBlank(message = "Course category cannot be blank")
    private String category;
}
