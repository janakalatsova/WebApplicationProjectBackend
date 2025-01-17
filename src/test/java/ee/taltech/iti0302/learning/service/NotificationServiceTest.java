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
        // Arrange
        long userId = 1L;
        Notification notification = new Notification();
        notification.setMessage("Test message");
        NotificationDto notificationDto = new NotificationDto();
        notificationDto.setMessage("Test message");

        when(notificationRepository.findAllByUser_UserId(userId)).thenReturn(List.of(notification));
        when(notificationMapper.toDtoList(List.of(notification))).thenReturn(List.of(notificationDto));

        // Act
        List<NotificationDto> result = notificationService.getUsersNotifications(userId);

        // Assert
        assertNotNull(result, "The result should not be null");
        assertEquals(1, result.size(), "The result size is incorrect");
        assertEquals("Test message", result.get(0).getMessage(), "The message in the result is incorrect");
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
