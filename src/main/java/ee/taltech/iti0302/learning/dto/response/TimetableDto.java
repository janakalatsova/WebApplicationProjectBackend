package ee.taltech.iti0302.learning.dto.response;

import lombok.Data;

import java.time.LocalTime;

@Data
public class TimetableDto {
    private Long id;
    private CourseDto course;
    private LocalTime start;
    private LocalTime end;
    private String dayOfWeek;
    private Integer duration;
}
