package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.request.TimetableRequest;
import ee.taltech.iti0302.learning.dto.response.TimetableDto;
import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.Timetable;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.TimetableMapper;
import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.TimetableRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class TimetableService {
    private final TimetableRepository timetableRepository;
    private final TimetableMapper timetableMapper;
    private final CourseRepository courseRepository;
    private final CourseParticipationService courseParticipationService;
    private final UserRepository userRepository;

    public TimetableDto createTimetable(TimetableRequest request, long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new EntityNotFoundException("Course not found"));
        Timetable timetable = timetableMapper.toEntityFromRequest(request);
        timetable.setCourse(course);
        timetableRepository.save(timetable);
        return timetableMapper.toDtoFromEntity(timetable);
    }

    public void deleteTimetable(long timetableId) {
        Timetable timetable = timetableRepository.findById(timetableId).orElseThrow(() -> new EntityNotFoundException("Timetable not found"));
        timetableRepository.delete(timetable);
    }

    public TimetableDto updateTimetable(long timetableId, TimetableRequest request) {
        Timetable timetable = timetableRepository.findById(timetableId).orElseThrow(() -> new EntityNotFoundException("Timetable not found"));
        timetable.setStart(request.getStart());
        timetable.setEnd(request.getEnd());
        timetable.setDayOfWeek(request.getDayOfWeek());
        timetable.setDuration(request.getDuration());
        timetableRepository.save(timetable);
        return timetableMapper.toDtoFromEntity(timetable);
    }

    public List<TimetableDto> getTimetablesOfUser(String email) {
        return timetableMapper.toDtoList(timetableRepository.findAllByCourse_Author_Email(email));
    }

    public TimetableDto getTimetableOfCourse(long courseId) {
        Timetable timetable = timetableRepository.findTimetableByCourse_Id(courseId);
        return timetableMapper.toDtoFromEntity(timetable);
    }
}
