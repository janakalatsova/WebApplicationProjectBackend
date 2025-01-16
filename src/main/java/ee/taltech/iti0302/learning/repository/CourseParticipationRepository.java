package ee.taltech.iti0302.learning.repository;

import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.CourseParticipation;
import ee.taltech.iti0302.learning.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseParticipationRepository extends JpaRepository<CourseParticipation, Long> {
    List<CourseParticipation> findAllByUser(User user);
}
