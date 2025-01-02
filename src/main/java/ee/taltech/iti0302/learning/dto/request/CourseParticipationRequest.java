package ee.taltech.iti0302.learning.dto.request;

import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.dto.response.UserDto;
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
