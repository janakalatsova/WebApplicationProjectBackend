package ee.taltech.iti0302.learning.dto.response;

import lombok.Data;
import java.time.Instant;

@Data
public class NotificationDto {
    private Long id;
    private UserDto userDto;
    private String message;
    private Boolean status;
    private Instant createdAt;
}
