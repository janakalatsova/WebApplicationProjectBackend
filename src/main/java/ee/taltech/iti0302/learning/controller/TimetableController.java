package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.request.TimetableRequest;
import ee.taltech.iti0302.learning.dto.response.TimetableDto;
import ee.taltech.iti0302.learning.service.TimetableService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/timetable")
@RequiredArgsConstructor
public class TimetableController {

    private final TimetableService timetableService;

    @PostMapping("{courseId}")
    public TimetableDto createTimetable(@PathVariable long courseId, @RequestBody @Valid TimetableRequest timetable) {
        return timetableService.createTimetable(timetable, courseId);
    }

    @DeleteMapping("{timetableId}")
    public void deleteTimetable(@PathVariable long timetableId) {
        timetableService.deleteTimetable(timetableId);
    }

    @PutMapping("{timetableId}")
    public TimetableDto updateTimetable(@PathVariable long timetableId, @RequestBody @Valid TimetableRequest timetableRequest) {
        return timetableService.updateTimetable(timetableId, timetableRequest);
    }

    @GetMapping("{courseId}")
    public TimetableDto getTimetableOfCourse(@PathVariable long courseId) {
        return timetableService.getTimetableOfCourse(courseId);
    }

    @GetMapping()
    public List<TimetableDto> getTimetableOfUser(Principal principal) {
        return timetableService.getTimetablesOfUser(principal.getName());
    }
}
