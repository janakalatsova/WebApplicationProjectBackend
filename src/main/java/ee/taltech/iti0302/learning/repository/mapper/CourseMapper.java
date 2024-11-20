package ee.taltech.iti0302.learning.repository.mapper;

import ee.taltech.iti0302.learning.repository.dto.CourseDto;
import ee.taltech.iti0302.learning.repository.dto.CourseRequest;
import ee.taltech.iti0302.learning.repository.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseMapper {
    Course toEntityFromRequest(CourseRequest courseRequest);
    CourseDto toDtoFromEntity(Course course);
    List<CourseDto> toDtoList(List<Course> courses);
}
