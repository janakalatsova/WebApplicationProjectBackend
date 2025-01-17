package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.dto.response.CourseParticipationDto;
import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.CourseParticipation;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.CourseMapper;
import ee.taltech.iti0302.learning.mapper.CourseParticipationMapper;
import ee.taltech.iti0302.learning.repository.CourseParticipationRepository;
import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseParticipationServiceTest {

    @InjectMocks
    private CourseParticipationService courseParticipationService;

    @Mock
    private CourseParticipationRepository courseParticipationRepository;

    @Mock
    private CourseParticipationMapper courseParticipationMapper;

    @Mock
    private NotificationService notificationService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private CourseMapper courseMapper;

    @Test
    void createCourseParticipation_success() {
        // Arrange
        String email = "test@test.com";
        long courseId = 1L;

        User user = new User();
        user.setUserId(123L);
        user.setName("Test User");

        Course course = new Course();
        course.setId(courseId);
        course.setName("Test Course");
        User courseAuthor = new User();
        courseAuthor.setUserId(456L);
        course.setAuthor(courseAuthor);

        CourseParticipation courseParticipation = new CourseParticipation();
        courseParticipation.setUser(user);
        courseParticipation.setCourse(course);

        CourseParticipationDto courseParticipationDto = new CourseParticipationDto();

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));
        when(courseParticipationMapper.toDtoFromEntity(Mockito.any(CourseParticipation.class)))
                .thenReturn(courseParticipationDto);

        // Act
        CourseParticipationDto result = courseParticipationService.createCourseParticipation(email, courseId);

        // Assert
        assertNotNull(result);
        assertEquals(courseParticipationDto, result);
    }

    @Test
    void createCourseParticipation_userNotFound() {
        // Arrange
        String email = "nonexistent@test.com";
        long courseId = 1L;

        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(EntityNotFoundException.class,
                () -> courseParticipationService.createCourseParticipation(email, courseId));

        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void createCourseParticipation_courseNotFound() {
        // Arrange
        String email = "test@test.com";
        long courseId = 1L;

        User user = new User();
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(courseRepository.findById(courseId)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(EntityNotFoundException.class,
                () -> courseParticipationService.createCourseParticipation(email, courseId));

        assertEquals("Course not found", exception.getMessage());
    }

    @Test
    void getAllCoursesByUser_success() {
        // Arrange
        String email = "test@test.com";
        long courseId = 1L;

        User user = new User();
        user.setUserId(123L);
        user.setName("Test User");

        Course course = new Course();
        course.setId(courseId);
        course.setName("Test Course");
        User courseAuthor = new User();
        courseAuthor.setUserId(456L);
        course.setAuthor(courseAuthor);

        CourseDto courseDto = new CourseDto();
        courseDto.setId(courseId);
        courseDto.setName("Test Course");

        CourseParticipation courseParticipation = new CourseParticipation();
        courseParticipation.setUser(user);
        courseParticipation.setCourse(course);

        // Mock the repository and mapper behavior
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(courseParticipationRepository.findAllByUser(user)).thenReturn(Arrays.asList(courseParticipation));
        when(courseMapper.toDtoList(anyList())).thenReturn(Arrays.asList(courseDto));

        // Act
        List<CourseDto> result = courseParticipationService.getAllCoursesByUser(email);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(courseDto, result.get(0));
    }

    @Test
    void getAllCoursesByUser_userNotFound() {
        // Arrange
        String email = "notfound@example.com";
        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> {
            courseParticipationService.getAllCoursesByUser(email);
        });

        assertEquals("User not found", exception.getMessage());
    }
}
