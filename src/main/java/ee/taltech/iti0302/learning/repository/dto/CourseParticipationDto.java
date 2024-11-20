package ee.taltech.iti0302.learning.repository.dto;

import ee.taltech.iti0302.learning.repository.entity.CourseParticipation;
import lombok.Data;

/**
 * DTO for {@link CourseParticipation}
 */
// TODO should Dto implement Serializable? if yes - record?
@Data
public class CourseParticipationDto {
    private Long id;
    private CourseDto course;
    private UserDto user;
}