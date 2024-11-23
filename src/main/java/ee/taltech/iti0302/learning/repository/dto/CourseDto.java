package ee.taltech.iti0302.learning.repository.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CourseDto {
    private Long id;
    @Size(max = 100)
    private String name;
    private String description;
    private UserDto author;
    private String category;
}
