package ee.taltech.iti0302.learning.repository.dto;

import lombok.Data;

@Data
public class CourseParticipationDto {
    private Long id;
    private CourseDto course;
    private UserDto user;
}