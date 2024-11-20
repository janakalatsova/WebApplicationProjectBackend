package ee.taltech.iti0302.learning.repository.dto;

import lombok.Data;

@Data
public class CourseDto {
    private Long id;
    private String name;
    private String description;
    private UserDto author;
    private String category;
}
