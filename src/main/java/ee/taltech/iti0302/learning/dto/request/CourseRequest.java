package ee.taltech.iti0302.learning.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequest {

    @Schema(description = "The name of the course", example = "Introduction to Programming")
    @Size(max = 20)
    private String name;

    @Schema(description = "A short description of the course", example = "This course covers the basics of programming in Java.")
    @Size(max = 255)
    private String description;

    @Schema(description = "The category of the course", example = "Computer Science")
    private String category;
}
