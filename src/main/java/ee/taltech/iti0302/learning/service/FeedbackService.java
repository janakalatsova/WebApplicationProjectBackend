package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.controller.PageResponse;
import ee.taltech.iti0302.learning.dto.request.FeedbackRequest;
import ee.taltech.iti0302.learning.dto.request.criteria.CourseSearchCriteria;
import ee.taltech.iti0302.learning.dto.request.criteria.CourseSpecifications;
import ee.taltech.iti0302.learning.dto.request.criteria.FeedbackSearchCriteria;
import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.dto.response.FeedbackDto;
import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.Feedback;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.FeedbackMapper;
import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.FeedbackRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Transactional
@Service
@RequiredArgsConstructor
public class FeedbackService {
    private final FeedbackRepository feedbackRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final FeedbackMapper feedbackMapper;
    private final NotificationService notificationService;

    public FeedbackDto createFeedback(FeedbackRequest feedbackRequest, String email, long courseId) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new EntityNotFoundException("User not found"));
        Feedback feedback = feedbackMapper.toEntityFromRequest(feedbackRequest);
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new EntityNotFoundException("Course not found"));

        feedback.setStudent(user);
        feedback.setCourse(course);

        feedbackRepository.save(feedback);

        String message = "Student " + user.getName() + " has left feedback on your course \"" + course.getName() + "\".";
        notificationService.createNotification(message, course.getAuthor().getUserId());

        return feedbackMapper.toDtoFromEntity(feedback);
    }
    public List<FeedbackDto> findFeedbacks(long courseId){
        return feedbackMapper.toDtoList(feedbackRepository.findAllByCourse_Id(courseId));
    }
}
