package ee.taltech.iti0302.learning.dto.response;

import lombok.Data;

@Data
public class FeedbackDto {
    private Long id;
    private CourseDto course;
    private UserDto student;
    private String feedbackText;
    private Short rating;
}
