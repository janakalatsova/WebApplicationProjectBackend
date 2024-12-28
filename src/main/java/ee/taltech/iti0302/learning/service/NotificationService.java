package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.request.NotificationRequest;
import ee.taltech.iti0302.learning.dto.response.NotificationDto;
import ee.taltech.iti0302.learning.dto.response.UserDto;
import ee.taltech.iti0302.learning.entity.Notification;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.NotificationMapper;
import ee.taltech.iti0302.learning.mapper.UserMapper;
import ee.taltech.iti0302.learning.repository.NotificationRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Transactional
@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    public NotificationDto createNotification(NotificationRequest notificationRequest) {
        Notification notification = notificationMapper.toEntityFromRequest(notificationRequest);
        notificationRepository.save(notification);
        return notificationMapper.toDtoFromEntity(notification);
    }
}
