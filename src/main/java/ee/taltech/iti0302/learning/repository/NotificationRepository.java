package ee.taltech.iti0302.learning.repository;

import ee.taltech.iti0302.learning.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

}
