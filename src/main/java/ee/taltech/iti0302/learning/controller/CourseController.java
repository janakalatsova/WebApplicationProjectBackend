package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.repository.CourseSearchCriteria;
import ee.taltech.iti0302.learning.repository.dto.CourseDto;
import ee.taltech.iti0302.learning.repository.dto.CourseRequest;
import ee.taltech.iti0302.learning.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/courses")
@Slf4j
public class CourseController {
    private final CourseService courseService;

    @PostMapping()
    @ResponseStatus(CREATED)
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public CourseDto createCourse(Principal principal, @RequestBody CourseRequest course) {
        log.info("Request received to create a new course: {}", course);
        principal.getName();
        CourseDto createdCourse = courseService.createCourse(course, principal.getName());
        log.info("Course created successfully with ID: {}", createdCourse.getId());
        return createdCourse;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public CourseDto getCourseById(@PathVariable long id) {
        log.info("Request received to get course with ID: {}", id);
        CourseDto course = courseService.getCourseById(id);
        log.info("Course retrieved: {}", course);
        return course;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public List<CourseDto> getAllCourse(@RequestParam Optional<String> category) {
        log.info("Request received to get all courses. Category filter: {}", category.orElse("None"));
        List<CourseDto> courses = courseService.getAllCourse(category);
        log.info("Retrieved {} courses", courses.size());
        return courses;
    }

    @GetMapping("filter")
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public PageResponse<CourseDto> findCourses(@Valid @ModelAttribute CourseSearchCriteria criteria) {
        log.info("Request received to get all courses with filters");
        PageResponse<CourseDto> courses = courseService.findCourses(criteria);
        log.info("Retrieved courses");
        return courses;
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public CourseDto updateCourse(@PathVariable long id, @RequestBody CourseRequest courseDto) {
        log.info("Request received to update course with ID: {}. New data: {}", id, courseDto);
        CourseDto updatedCourse = courseService.updateCourse(id, courseDto);
        log.info("Course updated successfully with ID: {}", updatedCourse.getId());
        return updatedCourse;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public void deleteCourse(@PathVariable long id) {
        log.info("Request received to delete course with ID: {}", id);
        courseService.deleteCourse(id);
        log.info("Course deleted successfully with ID: {}", id);
    }
}
