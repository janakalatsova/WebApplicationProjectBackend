package ee.taltech.iti0302.learning.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.Instant;

@Data
public class NotificationDto {

    @Schema(description = "The unique identifier of the notification", example = "1")
    private Long id;

    @Schema(description = "The user to whom the notification is related")
    private UserDto userDto;

    @Schema(description = "The message content of the notification", example = "You have a new course available!")
    private String message;

    @Schema(description = "The status of the notification, indicating whether it has been read or not", example = "false")
    private Boolean status;

    @Schema(description = "The timestamp when the notification was created", example = "2025-01-17T08:00:00Z")
    private Instant createdAt;
}
