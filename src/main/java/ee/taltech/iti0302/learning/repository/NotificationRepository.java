package ee.taltech.iti0302.learning.repository;

import ee.taltech.iti0302.learning.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    public List<Notification> findAllByUser_UserId(long userId);
}
