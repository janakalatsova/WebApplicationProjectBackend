package ee.taltech.iti0302.learning.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class FeedbackDto {

    @Schema(description = "The unique identifier of the feedback", example = "1")
    private Long id;

    @Schema(description = "The course that the feedback is related to")
    private CourseDto course;

    @Schema(description = "The student who provided the feedback")
    private UserDto student;

    @Schema(description = "The feedback text provided by the student", example = "Great course!")
    private String feedbackText;

    @Schema(description = "The rating given by the student for the course, from 1 to 5", example = "4")
    private Short rating;
}
