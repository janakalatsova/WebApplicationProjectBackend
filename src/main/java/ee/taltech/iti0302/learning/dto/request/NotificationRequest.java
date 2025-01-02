package ee.taltech.iti0302.learning.dto.request;

import ee.taltech.iti0302.learning.entity.User;
import lombok.Data;

import java.time.Instant;

@Data
public class NotificationRequest {
    private String message;
    private Instant createdAt;
    private Boolean status = false;
}
