package ee.taltech.iti0302.learning.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalTime;

@Data
public class TimetableDto {

    @Schema(description = "The unique identifier of the timetable entry", example = "1")
    private Long id;

    @Schema(description = "The course associated with the timetable entry")
    private CourseDto course;

    @Schema(description = "The start time of the timetable entry", example = "09:00:00")
    private LocalTime start;

    @Schema(description = "The end time of the timetable entry", example = "11:00:00")
    private LocalTime end;

    @Schema(description = "The day of the week for the timetable entry", example = "Monday")
    private String dayOfWeek;

    @Schema(description = "The duration of the timetable entry in minutes", example = "120")
    private Integer duration;
}
