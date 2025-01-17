package ee.taltech.iti0302.learning.repository;

import ee.taltech.iti0302.learning.entity.Timetable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {
    List<Timetable> findAllByCourse_Author_Email(String email);
    Timetable findTimetableByCourse_Id(long courseId);
}
