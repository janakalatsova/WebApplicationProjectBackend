package ee.taltech.iti0302.learning.dto.request;

import lombok.Data;

@Data
public class FeedbackRequest {
    private String feedbackText;
    private Short rating;
}
