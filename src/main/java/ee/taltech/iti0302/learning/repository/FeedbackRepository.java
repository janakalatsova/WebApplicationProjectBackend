package ee.taltech.iti0302.learning.repository;

import ee.taltech.iti0302.learning.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findAllByCourse_Id(long courseId);
}
