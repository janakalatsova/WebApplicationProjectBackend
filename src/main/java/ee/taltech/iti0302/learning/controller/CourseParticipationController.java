package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.dto.response.CourseParticipationDto;
import ee.taltech.iti0302.learning.service.CourseParticipationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/course_participation")
@Slf4j
@Tag(name = "Course Participation", description = "Endpoints for managing course participation, including creating participation entries.")
public class CourseParticipationController {

    private final CourseParticipationService courseParticipationService;

    @Operation(
            summary = "Create a new course participation",
            description = "Allows a user to participate in a course by providing necessary participation details."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Course participation created successfully",
                    content = @Content(schema = @Schema(implementation = CourseParticipationDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request format",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @PostMapping("{courseId}")
    @ResponseStatus(CREATED)
    @PreAuthorize("hasAnyAuthority('STUDENT')")
    public CourseParticipationDto createCourseParticipation(Principal principal,
                                                            @Parameter(description = "Details for creating course participation", required = true)
                                                            @PathVariable long courseId) {
        log.info("Request received to create course participation for user: {} to course with ID: {}",
                principal.getName(), courseId);
        CourseParticipationDto createdParticipation = courseParticipationService.createCourseParticipation(principal.getName(), courseId);
        log.info("Course participation created successfully for user: {} with participation ID: {}",
                principal.getName(), createdParticipation.getId());
        return createdParticipation;
    }

    @Operation(
            summary = "Get all courses the user is participating in",
            description = "Returns a list of courses a user is currently participating in."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of courses the user is participating in",
                    content = @Content(schema = @Schema(implementation = CourseDto.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @GetMapping()
    @PreAuthorize("hasAnyAuthority('STUDENT')")
    public List<CourseDto> getAllCoursesByUser(Principal principal) {
        log.info("Request received to get all courses for user: {}", principal.getName());
        List<CourseDto> courses = courseParticipationService.getAllCoursesByUser(principal.getName());
        log.info("User: {} is enrolled in {} courses", principal.getName(), courses.size());
        return courses;
    }
}
