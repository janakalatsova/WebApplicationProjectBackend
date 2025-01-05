package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.response.NotificationDto;
import ee.taltech.iti0302.learning.entity.Notification;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.NotificationMapper;
import ee.taltech.iti0302.learning.repository.NotificationRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Transactional
@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;
    private final UserRepository userRepository;

    public NotificationDto createNotification(String message, long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException("User not found"));
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setCreatedAt(Instant.now());
        notification.setStatus(false);
        notification.setMessage(message);
        notificationRepository.save(notification);
        return notificationMapper.toDtoFromEntity(notification);
    }

    public List<NotificationDto> getUsersNotifications(long userId) {
        return notificationMapper.toDtoList(notificationRepository.findAllByUser_UserId(userId));
    }

    public void deleteNotification(long id) {
        notificationRepository.deleteById(id);
    }

    public void readNotification(long id) {
        Notification notification = notificationRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Notification not found"));
        notification.setStatus(true);
    }
}
