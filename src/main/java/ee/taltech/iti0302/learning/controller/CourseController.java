package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.request.criteria.CourseSearchCriteria;
import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.dto.request.CourseRequest;
import ee.taltech.iti0302.learning.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Tag(name = "Courses", description = "APIs for managing courses")
public class CourseController {
    private final CourseService courseService;

    @Operation(
            summary = "Create a new course",
            description = "Allows teachers to create a new course by providing course details",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Course created successfully")
            }
    )
    @PostMapping()
    @ResponseStatus(CREATED)
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public CourseDto createCourse(
            Principal principal,
            @RequestBody @Valid CourseRequest course) {
        log.info("Request received to create a new course: {}", course);
        CourseDto createdCourse = courseService.createCourse(course, principal.getName());
        log.info("Course created successfully with ID: {}", createdCourse.getId());
        return createdCourse;
    }

    @Operation(
            summary = "Get course by ID",
            description = "Fetch a course's details by its ID. Accessible to teachers.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Course retrieved successfully"),
                    @ApiResponse(responseCode = "404", description = "Course not found")
            }
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('TEACHER', 'STUDENT')")
    public CourseDto getCourseById(
            @Parameter(description = "ID of the course to retrieve", example = "1")
            @PathVariable long id) {
        log.info("Request received to get course with ID: {}", id);
        CourseDto course = courseService.getCourseById(id);
        log.info("Course retrieved: {}", course);
        return course;
    }

    @Operation(
            summary = "Get all courses",
            description = "Retrieve all courses, optionally filtered by category. Accessible to teachers.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Courses retrieved successfully")
            }
    )
    @GetMapping
    @PreAuthorize("hasAnyAuthority('TEACHER', 'STUDENT')")
    public List<CourseDto> getAllCourse(
            @Parameter(description = "Optional filter for course category", example = "Math")
            @RequestParam Optional<String> category) {
        log.info("Request received to get all courses. Category filter: {}", category.orElse("None"));
        List<CourseDto> courses = courseService.getAllCourse(category);
        log.info("Retrieved {} courses", courses.size());
        return courses;
    }

    @Operation(
            summary = "Find courses with filters",
            description = "Retrieve courses using filter criteria, such as category, author, or date. Accessible to teachers.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Filtered courses retrieved successfully")
            }
    )
    @GetMapping("filter")
    @PreAuthorize("hasAnyAuthority('TEACHER', 'STUDENT')")
    public PageResponse<CourseDto> findCourses(
            @Parameter(description = "Search criteria for filtering courses")
            @Valid @ModelAttribute CourseSearchCriteria criteria) {
        log.info("Request received to get all courses with filters");
        PageResponse<CourseDto> courses = courseService.findCourses(criteria);
        log.info("Retrieved courses");
        return courses;
    }

    @Operation(
            summary = "Update a course",
            description = "Allows teachers to update course details by its ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Course updated successfully"),
                    @ApiResponse(responseCode = "404", description = "Course not found")
            }
    )
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('TEACHER')")
    public CourseDto updateCourse(
            @Parameter(description = "ID of the course to update", example = "1")
            @PathVariable long id,
            @RequestBody @Valid CourseRequest courseDto) {
        log.info("Request received to update course with ID: {}. New data: {}", id, courseDto);
        CourseDto updatedCourse = courseService.updateCourse(id, courseDto);
        log.info("Course updated successfully with ID: {}", updatedCourse.getId());
        return updatedCourse;
    }

    @Operation(
            summary = "Delete a course",
            description = "Allows teachers to delete a course by its ID",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Course deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "Course not found")
            }
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    @PreAuthorize("hasAnyAuthority('TEACHER', 'ADMIN')")
    public void deleteCourse(
            @Parameter(description = "ID of the course to delete", example = "1")
            @PathVariable long id) {
        log.info("Request received to delete course with ID: {}", id);
        courseService.deleteCourse(id);
        log.info("Course deleted successfully with ID: {}", id);
    }
}
