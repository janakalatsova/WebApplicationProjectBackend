package ee.taltech.iti0302.learning.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalTime;

@Data
public class TimetableRequest {

    @Schema(description = "The start time of the timetable entry", example = "09:00:00", required = true)
    private LocalTime start;

    @Schema(description = "The end time of the timetable entry", example = "11:00:00", required = true)
    private LocalTime end;

    @Schema(description = "The day of the week for the timetable entry", example = "Monday", required = true)
    private String dayOfWeek;

    @Schema(description = "The duration of the timetable entry in minutes", example = "120", required = true)
    private Integer duration;
}
