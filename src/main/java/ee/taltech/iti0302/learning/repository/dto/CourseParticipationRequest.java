package ee.taltech.iti0302.learning.repository.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseParticipationRequest {
    private CourseDto course;
    private UserDto user;
}
