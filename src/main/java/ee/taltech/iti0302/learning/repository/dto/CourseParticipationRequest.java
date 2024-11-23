package ee.taltech.iti0302.learning.repository.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseParticipationRequest {

    @Schema(description = "The course the user is participating in", implementation = CourseDto.class)
    private CourseDto course;

    @Schema(description = "The user who is participating in the course", implementation = UserDto.class)
    private UserDto user;
}
