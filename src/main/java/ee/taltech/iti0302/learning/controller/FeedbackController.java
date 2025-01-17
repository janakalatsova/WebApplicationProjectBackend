package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.request.FeedbackRequest;
import ee.taltech.iti0302.learning.dto.response.FeedbackDto;
import ee.taltech.iti0302.learning.service.FeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/feedback")
@Slf4j
@Tag(name = "Feedback", description = "APIs for managing feedback")
public class FeedbackController {
    private final FeedbackService feedbackService;

    @Operation(
            summary = "Create feedback for a course",
            description = "Allows a student or admin to create feedback for a specific course."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Feedback created successfully",
                    content = @Content(schema = @Schema(implementation = FeedbackDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request format",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @PostMapping("{courseId}")
    @PreAuthorize("hasAnyAuthority('STUDENT', 'ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public FeedbackDto createFeedback(Principal principal, @PathVariable long courseId,
                                      @RequestBody @Valid FeedbackRequest feedback) {
        log.info("Received feedback creation request from user: {} for course with ID: {}",
                principal.getName(), courseId);
        FeedbackDto createdFeedback = feedbackService.createFeedback(feedback, principal.getName(), courseId);
        log.info("Feedback created successfully for course ID: {} by user: {}", courseId, principal.getName());
        return createdFeedback;
    }

    @Operation(
            summary = "Get all feedback for a course",
            description = "Allows teachers, students, and admins to retrieve all feedback for a specific course."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of feedbacks retrieved successfully",
                    content = @Content(schema = @Schema(implementation = FeedbackDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @GetMapping("{courseId}")
    @PreAuthorize("hasAnyAuthority('TEACHER', 'STUDENT', 'ADMIN')")
    public List<FeedbackDto> getAllFeedbackOfACourse(@PathVariable long courseId) {
        log.info("Request received to get feedbacks for course with ID: {}", courseId);
        List<FeedbackDto> feedbacks = feedbackService.findFeedbacks(courseId);
        log.info("Retrieved {} feedbacks for course with ID: {}", feedbacks.size(), courseId);
        return feedbacks;
    }
}
