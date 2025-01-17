package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.response.NotificationDto;
import ee.taltech.iti0302.learning.entity.Notification;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.NotificationMapper;
import ee.taltech.iti0302.learning.repository.NotificationRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @InjectMocks
    private NotificationService notificationService;

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private NotificationMapper notificationMapper;

    @Test
    void getUsersNotifications() {
        /// Arrange
        String email = "test@test.com";

        // Mock user
        User user = new User();
        user.setUserId(123L);
        user.setName("Test User");
        user.setEmail(email);

        // Mock notifications
        Notification notification = new Notification();
        notification.setId(1L);
        notification.setMessage("Test Notification");
        notification.setUser(user);
        List<Notification> notifications = Arrays.asList(notification);

        // Mock DTO
        NotificationDto notificationDto = new NotificationDto();
        notificationDto.setId(1L);
        notificationDto.setMessage("Test Notification");

        // Mock repository and mapper behavior
        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(notificationRepository.findAllByUser_UserId(user.getUserId())).thenReturn(notifications);
        when(notificationMapper.toDtoList(notifications)).thenReturn(Arrays.asList(notificationDto));

        // Act
        List<NotificationDto> result = notificationService.getUsersNotifications(email);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(notificationDto, result.get(0));
    }


    @Test
    void readNotification() {
        // Arrange
        long notificationId = 1L;
        Notification notification = new Notification();
        notification.setStatus(false);
        when(notificationRepository.findById(notificationId)).thenReturn(Optional.of(notification));

        // Act
        notificationService.readNotification(notificationId);

        // Assert
        assertTrue(notification.getStatus(), "The notification status should be true after reading");
    }

    @Test
    void createNotification_userNotFound() {
        // Arrange
        String message = "Hello Test User!";
        long userId = 1L;

        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> notificationService.createNotification(message, userId));
    }

    @Test
    void readNotification_notificationNotFound() {
        // Arrange
        long notificationId = 1L;

        when(notificationRepository.findById(notificationId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> notificationService.readNotification(notificationId));
    }
}
