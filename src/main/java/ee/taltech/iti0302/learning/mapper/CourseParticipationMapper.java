package ee.taltech.iti0302.learning.mapper;

import ee.taltech.iti0302.learning.dto.response.CourseParticipationDto;
import ee.taltech.iti0302.learning.dto.request.CourseParticipationRequest;
import ee.taltech.iti0302.learning.entity.CourseParticipation;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseParticipationMapper {
    CourseParticipation toEntityFromRequest(CourseParticipationRequest request);
    CourseParticipationDto toDtoFromEntity(CourseParticipation courseParticipation);
}
