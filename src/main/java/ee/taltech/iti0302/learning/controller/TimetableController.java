package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.request.TimetableRequest;
import ee.taltech.iti0302.learning.dto.response.TimetableDto;
import ee.taltech.iti0302.learning.service.TimetableService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/api/timetable")
@RequiredArgsConstructor
public class TimetableController {

    private final TimetableService timetableService;

    @PostMapping("{courseId}")
    @ResponseStatus(CREATED)
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public TimetableDto createTimetable(@PathVariable long courseId, @RequestBody @Valid TimetableRequest timetable) {
        return timetableService.createTimetable(timetable, courseId);
    }

    @DeleteMapping("{timetableId}")
    @ResponseStatus(NO_CONTENT)
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public void deleteTimetable(@PathVariable long timetableId) {
        timetableService.deleteTimetable(timetableId);
    }

    @PutMapping("{timetableId}")
    @PreAuthorize("hasAuthority('TEACHER')")
    public TimetableDto updateTimetable(@PathVariable long timetableId, @RequestBody @Valid TimetableRequest timetableRequest) {
        return timetableService.updateTimetable(timetableId, timetableRequest);
    }

    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    @GetMapping("{courseId}")
    public TimetableDto getTimetableOfCourse(@PathVariable long courseId) {
        return timetableService.getTimetableOfCourse(courseId);
    }

    @GetMapping()
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public List<TimetableDto> getTimetableOfUser(Principal principal) {
        return timetableService.getTimetablesOfUser(principal.getName());
    }
}
