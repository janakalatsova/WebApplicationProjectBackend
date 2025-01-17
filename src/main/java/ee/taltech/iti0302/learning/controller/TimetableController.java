package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.request.TimetableRequest;
import ee.taltech.iti0302.learning.dto.response.TimetableDto;
import ee.taltech.iti0302.learning.service.TimetableService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/api/timetable")
@RequiredArgsConstructor
@Slf4j
public class TimetableController {

    private final TimetableService timetableService;

    @Operation(
            summary = "Create a new timetable entry",
            description = "Allows a teacher to create a timetable entry for a course."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Timetable created successfully",
                    content = @Content(schema = @Schema(implementation = TimetableDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request format", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PostMapping("{courseId}")
    @ResponseStatus(CREATED)
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public TimetableDto createTimetable(
            @Parameter(description = "Course ID to associate with the timetable", required = true)
            @PathVariable long courseId,
            @RequestBody @Valid TimetableRequest timetable) {
        log.info("Creating timetable for course with ID: {}", courseId);
        TimetableDto createdTimetable = timetableService.createTimetable(timetable, courseId);
        log.info("Timetable created successfully with ID: {}", createdTimetable.getId());
        return createdTimetable;
    }

    @Operation(
            summary = "Delete a timetable entry",
            description = "Allows a teacher to delete a specific timetable entry."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Timetable deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Timetable not found", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @DeleteMapping("{timetableId}")
    @ResponseStatus(NO_CONTENT)
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public void deleteTimetable(
            @Parameter(description = "Timetable ID to delete", required = true)
            @PathVariable long timetableId) {
        log.info("Deleting timetable with ID: {}", timetableId);
        timetableService.deleteTimetable(timetableId);
        log.info("Timetable with ID: {} deleted successfully", timetableId);
    }

    @Operation(
            summary = "Update an existing timetable entry",
            description = "Allows a teacher to update the details of an existing timetable entry."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Timetable updated successfully",
                    content = @Content(schema = @Schema(implementation = TimetableDto.class))),
            @ApiResponse(responseCode = "404", description = "Timetable not found", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PutMapping("{timetableId}")
    @PreAuthorize("hasAuthority('TEACHER')")
    public TimetableDto updateTimetable(
            @Parameter(description = "Timetable ID to update", required = true)
            @PathVariable long timetableId,
            @RequestBody @Valid TimetableRequest timetableRequest) {
        log.info("Updating timetable with ID: {}", timetableId);
        TimetableDto updatedTimetable = timetableService.updateTimetable(timetableId, timetableRequest);
        log.info("Timetable with ID: {} updated successfully", timetableId);
        return updatedTimetable;
    }

    @Operation(
            summary = "Get timetable for a specific course",
            description = "Fetches the timetable for a given course."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Timetable retrieved successfully",
                    content = @Content(schema = @Schema(implementation = TimetableDto.class))),
            @ApiResponse(responseCode = "404", description = "Course not found", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping("{courseId}")
    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    public TimetableDto getTimetableOfCourse(
            @Parameter(description = "Course ID to retrieve timetable for", required = true)
            @PathVariable long courseId) {
        log.info("Retrieving timetable for course with ID: {}", courseId);
        return timetableService.getTimetableOfCourse(courseId);
    }

    @Operation(
            summary = "Get timetable of a user",
            description = "Fetches the timetables associated with the logged-in user."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Timetables retrieved successfully",
                    content = @Content(schema = @Schema(implementation = TimetableDto.class))),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping()
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public List<TimetableDto> getTimetableOfUser(Principal principal) {
        log.info("Retrieving timetables for user: {}", principal.getName());
        return timetableService.getTimetablesOfUser(principal.getName());
    }
}
