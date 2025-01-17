package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.request.CourseRequest;
import ee.taltech.iti0302.learning.dto.request.criteria.CourseSearchCriteria;
import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.CourseMapper;
import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.crossstore.ChangeSetPersister;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @InjectMocks
    private CourseService courseService;
    @Mock
    private CourseRepository courseRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private CourseMapper courseMapper;

    @Test
    void createCourse() {
        // Arrange
        Course course = new Course();
        CourseDto courseDto = new CourseDto();
        User teacher = new User();
        CourseRequest courseRequest = new CourseRequest();
        String email = "test@test.com";
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(teacher));
        when(courseMapper.toEntityFromRequest(courseRequest)).thenReturn(course);
        when(courseMapper.toDtoFromEntity(course)).thenReturn(courseDto);

        // Act
        CourseDto courseDto1 = courseService.createCourse(courseRequest, email);

        // Assert
        assertEquals(courseDto1, courseDto);
    }

    @Test
    void createCourse_shouldThrowExceptionWhenUserNotFound() {
        // Arrange
        CourseRequest courseRequest = new CourseRequest();
        String email = "test@test.com";
        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> courseService.createCourse(courseRequest, email));
    }


    @Test
    void getCourseById() {
        // Arrange
        long courseId = 1L;
        Course course = new Course();
        CourseDto courseDto = new CourseDto();
        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));
        when(courseMapper.toDtoFromEntity(course)).thenReturn(courseDto);

        // Act
        CourseDto courseDto1 = courseService.getCourseById(courseId);

        // Assert
        assertEquals(courseDto1, courseDto);
    }

    @Test
    void getCourseById_shouldThrowExceptionWhenCourseNotFound() {
        // Arrange
        long courseId = 1L;
        when(courseRepository.findById(courseId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> courseService.getCourseById(courseId));
    }


    @Test
    void getAllCourse() {
        // Arrange
        Course course = new Course();
        course.setCategory("Math");
        CourseDto courseDto = new CourseDto();
        Optional<String> category = Optional.of("Math");
        when(courseRepository.findAll()).thenReturn(List.of(course));
        when(courseMapper.toDtoList(List.of(course))).thenReturn(List.of(courseDto));

        // Act
        List<CourseDto> courseDtos = courseService.getAllCourse(category);

        // Assert
        assertEquals(courseDtos, List.of(courseDto));
    }

    @Test
    void getAllCourse_shouldReturnEmptyListWhenNoCoursesFound() {
        // Arrange
        Optional<String> category = Optional.of("Math");
        when(courseRepository.findAll()).thenReturn(List.of());

        // Act
        List<CourseDto> courseDtos = courseService.getAllCourse(category);

        // Assert
        assertTrue(courseDtos.isEmpty(), "Expected an empty list when no courses are found");
    }


    @Test
    void findCoursesWithoutPagination() {
        // Arrange
        CourseSearchCriteria criteria = new CourseSearchCriteria();
        criteria.setCategory("Math");

        Course course = new Course();
        course.setCategory("Math");
        CourseDto courseDto = new CourseDto();

        when(courseRepository.findAll()).thenReturn(List.of(course)); // Mock without pagination
        when(courseMapper.toDtoList(List.of(course))).thenReturn(List.of(courseDto));

        // Act
        List<CourseDto> result = courseService.getAllCourse(Optional.of("Math"));

        // Assert
        assertEquals(1, result.size());
        assertEquals(courseDto, result.get(0));
    }

    @Test
    void findCoursesWithoutPagination_shouldReturnEmptyListWhenNoCoursesFound() {
        // Arrange
        CourseSearchCriteria criteria = new CourseSearchCriteria();
        criteria.setCategory("Math");

        when(courseRepository.findAll()).thenReturn(List.of()); // Пустой список курсов

        // Act
        List<CourseDto> result = courseService.getAllCourse(Optional.of("Math"));

        // Assert
        assertTrue(result.isEmpty(), "Expected an empty list when no courses are found");
    }



    @Test
    void updateCourse() {
        // Arrange
        long courseId = 1L;
        CourseRequest courseRequest = new CourseRequest();
        Course course = new Course();
        CourseDto courseDto = new CourseDto();

        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));
        when(courseMapper.toDtoFromEntity(course)).thenReturn(courseDto);

        // Act
        CourseDto updatedCourseDto = courseService.updateCourse(courseId, courseRequest);

        // Assert
        assertEquals(updatedCourseDto, courseDto);
    }

    @Test
    void updateCourse_shouldThrowExceptionWhenCourseNotFound() {
        // Arrange
        long courseId = 1L;
        CourseRequest courseRequest = new CourseRequest();

        when(courseRepository.findById(courseId)).thenReturn(Optional.empty()); // Курс не найден

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> courseService.updateCourse(courseId, courseRequest));
    }


    @Test
    void deleteCourse() {
        // Arrange
        long courseId = 1L;
        Course course = new Course();

        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));

        // Act
        courseService.deleteCourse(courseId);

        // Assert
        assertEquals(Optional.of(course), courseRepository.findById(1L));
    }

    @Test
    void deleteCourse_shouldThrowExceptionWhenCourseNotFound() {
        // Arrange
        long courseId = 1L;

        when(courseRepository.findById(courseId)).thenReturn(Optional.empty()); // Курс не найден

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> courseService.deleteCourse(courseId));
    }

}
