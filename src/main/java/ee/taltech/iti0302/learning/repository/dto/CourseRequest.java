package ee.taltech.iti0302.learning.repository.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequest {
    private String name;
    private String description;
    private UserDto author;
    private String category;
}
