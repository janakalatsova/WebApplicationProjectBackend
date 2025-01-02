package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.repository.CourseParticipationRepository;
import ee.taltech.iti0302.learning.dto.response.CourseParticipationDto;
import ee.taltech.iti0302.learning.dto.request.CourseParticipationRequest;
import ee.taltech.iti0302.learning.entity.CourseParticipation;
import ee.taltech.iti0302.learning.mapper.CourseParticipationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseParticipationService {
    private final CourseParticipationRepository courseParticipationRepository;
    private final CourseParticipationMapper courseParticipationMapper;

    public CourseParticipationDto createCourseParticipation(CourseParticipationRequest request) {
        CourseParticipation courseParticipation = courseParticipationMapper.toEntityFromRequest(request);
        courseParticipationRepository.save(courseParticipation);
        return courseParticipationMapper.toDtoFromEntity(courseParticipation);
    }
}
