package ee.taltech.iti0302.learning.repository.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CourseDto {

    @Schema(description = "The unique identifier of the course", example = "1")
    private Long id;

    @Schema(description = "The name of the course", maxLength = 100, example = "Introduction to Programming")
    @Size(max = 100, message = "Name should not exceed 100 characters")
    private String name;

    @Schema(description = "A brief description of the course", example = "This course covers the basics of programming using Java.")
    private String description;

    @Schema(description = "The author of the course", implementation = UserDto.class)
    private UserDto author;

    @Schema(description = "The category to which the course belongs", example = "Computer Science")
    private String category;
}
