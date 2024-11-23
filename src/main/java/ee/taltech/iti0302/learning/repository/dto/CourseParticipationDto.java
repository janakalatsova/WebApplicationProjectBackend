package ee.taltech.iti0302.learning.repository.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CourseParticipationDto {

    @Schema(description = "The unique identifier of the course participation", example = "1")
    private Long id;

    @Schema(description = "The course associated with this participation", implementation = CourseDto.class)
    private CourseDto course;

    @Schema(description = "The user who is participating in the course", implementation = UserDto.class)
    private UserDto user;
}
