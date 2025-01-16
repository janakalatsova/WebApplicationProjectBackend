package ee.taltech.iti0302.learning.mapper;

import ee.taltech.iti0302.learning.dto.response.CourseParticipationDto;
import ee.taltech.iti0302.learning.entity.CourseParticipation;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseParticipationMapper {
    CourseParticipationDto toDtoFromEntity(CourseParticipation courseParticipation);
    List<CourseParticipationDto> toDtoList(List<CourseParticipation> participations);
}
