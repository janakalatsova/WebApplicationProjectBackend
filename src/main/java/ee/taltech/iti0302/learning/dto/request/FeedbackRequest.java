package ee.taltech.iti0302.learning.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class FeedbackRequest {

    @Schema(description = "The feedback text provided by the user", example = "Great course, learned a lot!", required = true)
    private String feedbackText;

    @Schema(description = "Rating given by the user for the course (1-5)", example = "5", required = true)
    private Short rating;
}
