package ee.taltech.iti0302.learning.repository;

import ee.taltech.iti0302.learning.repository.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}