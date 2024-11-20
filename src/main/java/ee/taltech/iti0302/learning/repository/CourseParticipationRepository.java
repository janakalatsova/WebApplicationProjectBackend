package ee.taltech.iti0302.learning.repository;

import ee.taltech.iti0302.learning.repository.entity.CourseParticipation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseParticipationRepository extends JpaRepository<CourseParticipation, Long> {
}
