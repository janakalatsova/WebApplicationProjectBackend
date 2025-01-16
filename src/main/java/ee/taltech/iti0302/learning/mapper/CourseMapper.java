package ee.taltech.iti0302.learning.mapper;

import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.dto.request.CourseRequest;
import ee.taltech.iti0302.learning.dto.response.CourseParticipationDto;
import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.CourseParticipation;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseMapper {
    Course toEntityFromRequest(CourseRequest courseRequest);

    CourseDto toDtoFromEntity(Course course);

    List<CourseDto> toDtoList(List<Course> courses);

    List<CourseDto> toEntity(List<CourseParticipation> courseParticipation);
}
