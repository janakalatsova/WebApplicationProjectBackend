package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.repository.dto.CourseParticipationDto;
import ee.taltech.iti0302.learning.repository.dto.CourseParticipationRequest;
import ee.taltech.iti0302.learning.service.CourseParticipationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/course_participation")
public class CourseParticipationController {
    private final CourseParticipationService courseParticipationService;

    @PostMapping
    @ResponseStatus(CREATED)
    public CourseParticipationDto createCourseParticipation(@RequestBody CourseParticipationRequest request) {
        return courseParticipationService.createCourseParticipation(request);
    }
}
