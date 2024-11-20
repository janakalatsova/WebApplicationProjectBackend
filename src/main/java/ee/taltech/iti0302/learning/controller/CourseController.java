package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.repository.dto.CourseDto;
import ee.taltech.iti0302.learning.repository.dto.CourseRequest;
import ee.taltech.iti0302.learning.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    @PostMapping()
    @ResponseStatus(CREATED)
    public CourseDto createCourse(@RequestBody CourseRequest course) {
        return courseService.createCourse(course);
    }

    @GetMapping("/{id}")
    public CourseDto getCourseById(@PathVariable long id) {
        return courseService.getCourseById(id);

    }

    @GetMapping
    public List<CourseDto> getAllCourse(@RequestParam Optional<String> category) {
        return courseService.getAllCourse(category);

    }

    @PutMapping("/{id}")
    public CourseDto updateCourse(@PathVariable long id, @RequestBody CourseDto courseDto) {
        return courseService.updateCourse(id, courseDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteCourse(@PathVariable long id) {
        courseService.deleteCourse(id);
    }
}
