package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.CourseMapper;
import ee.taltech.iti0302.learning.repository.CourseParticipationRepository;
import ee.taltech.iti0302.learning.dto.response.CourseParticipationDto;
import ee.taltech.iti0302.learning.entity.CourseParticipation;
import ee.taltech.iti0302.learning.mapper.CourseParticipationMapper;
import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseParticipationService {
    private final CourseParticipationRepository courseParticipationRepository;
    private final CourseParticipationMapper courseParticipationMapper;
    private final NotificationService notificationService;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseParticipationDto createCourseParticipation(String email, long courseId) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new EntityNotFoundException("User not found"));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new EntityNotFoundException("Course not found"));

        CourseParticipation courseParticipation = new CourseParticipation();
        courseParticipation.setUser(user);
        courseParticipation.setCourse(course);

        courseParticipationRepository.save(courseParticipation);
        String teacherMessage = "Student " + user.getName() + " has joined your course \"" + course.getName() + "\".";
        String studentMessage = "Thank you for joining \"" + course.getName() + "\".";

        notificationService.createNotification(teacherMessage, course.getAuthor().getUserId());
        notificationService.createNotification(studentMessage, user.getUserId());
        return courseParticipationMapper.toDtoFromEntity(courseParticipation);
    }

    public List<CourseDto> getAllCoursesByUser(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new EntityNotFoundException("User not found"));
        List<CourseParticipation> participations = courseParticipationRepository.findAllByUser(user);
        return courseMapper.toDtoList(participations.stream().map(CourseParticipation::getCourse).toList());
    }
}
