package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.request.FeedbackRequest;
import ee.taltech.iti0302.learning.dto.response.FeedbackDto;
import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.Feedback;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.FeedbackMapper;
import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.FeedbackRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FeedbackServiceTest {

    @InjectMocks
    private FeedbackService feedbackService;

    @Mock
    private FeedbackRepository feedbackRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private FeedbackMapper feedbackMapper;

    @Mock
    private NotificationService notificationService;

    @Test
    void createFeedback_success() {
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

        FeedbackRequest feedbackRequest = new FeedbackRequest();
        Feedback feedback = new Feedback();
        FeedbackDto feedbackDto = new FeedbackDto();

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));
        when(feedbackMapper.toEntityFromRequest(feedbackRequest)).thenReturn(feedback);
        when(feedbackMapper.toDtoFromEntity(feedback)).thenReturn(feedbackDto);

        // Act
        FeedbackDto result = feedbackService.createFeedback(feedbackRequest, email, courseId);

        // Assert
        assertNotNull(result);
        assertEquals(feedbackDto, result);

    }

    @Test
    void createFeedback_userNotFound() {
        // Arrange
        String email = "nonexistent@test.com";
        long courseId = 1L;

        FeedbackRequest feedbackRequest = new FeedbackRequest();

        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(EntityNotFoundException.class,
                () -> feedbackService.createFeedback(feedbackRequest, email, courseId));

        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void createFeedback_courseNotFound() {
        // Arrange
        String email = "test@test.com";
        long courseId = 1L;

        FeedbackRequest feedbackRequest = new FeedbackRequest();

        User user = new User();
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(courseRepository.findById(courseId)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(EntityNotFoundException.class,
                () -> feedbackService.createFeedback(feedbackRequest, email, courseId));

        assertEquals("Course not found", exception.getMessage());
    }

    @Test
    void findFeedbacks_success() {
        // Arrange
        long courseId = 1L;

        Feedback feedback1 = new Feedback();
        Feedback feedback2 = new Feedback();
        List<Feedback> feedbacks = List.of(feedback1, feedback2);

        FeedbackDto feedbackDto1 = new FeedbackDto();
        FeedbackDto feedbackDto2 = new FeedbackDto();
        List<FeedbackDto> feedbackDtos = List.of(feedbackDto1, feedbackDto2);

        when(feedbackRepository.findAllByCourse_Id(courseId)).thenReturn(feedbacks);
        when(feedbackMapper.toDtoList(feedbacks)).thenReturn(feedbackDtos);

        // Act
        List<FeedbackDto> result = feedbackService.findFeedbacks(courseId);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(feedbackDtos, result);
    }

    @Test
    void findFeedbacks_shouldReturnEmptyListWhenNoFeedbacksFound() {
        // Arrange
        long courseId = 1L;

        when(feedbackRepository.findAllByCourse_Id(courseId)).thenReturn(List.of());

        // Act
        List<FeedbackDto> result = feedbackService.findFeedbacks(courseId);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty(), "Expected an empty list when no feedbacks are found");
    }
}
