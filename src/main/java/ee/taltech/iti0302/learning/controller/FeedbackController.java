package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.request.FeedbackRequest;
import ee.taltech.iti0302.learning.dto.response.FeedbackDto;
import ee.taltech.iti0302.learning.service.FeedbackService;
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

    @PostMapping("{courseId}")
    @PreAuthorize("hasAnyAuthority('STUDENT', 'ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public FeedbackDto createFeedback(Principal principal, @PathVariable long courseId, @RequestBody @Valid FeedbackRequest feedback) {
        return feedbackService.createFeedback(feedback, principal.getName(), courseId);
    }

    @GetMapping("{courseId}")
    @PreAuthorize("hasAnyAuthority('TEACHER', 'STUDENT', 'ADMIN')")
    public List<FeedbackDto> getAllFeedbackOfACourse(@PathVariable long courseId) {
        List<FeedbackDto> feedbacks = feedbackService.findFeedbacks(courseId);
        log.info("Retrieved feedbacks");
        return feedbacks;
    }
}
