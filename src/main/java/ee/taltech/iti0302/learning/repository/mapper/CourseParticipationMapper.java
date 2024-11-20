package ee.taltech.iti0302.learning.repository.mapper;

import ee.taltech.iti0302.learning.repository.dto.CourseParticipationDto;
import ee.taltech.iti0302.learning.repository.dto.CourseParticipationRequest;
import ee.taltech.iti0302.learning.repository.entity.CourseParticipation;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseParticipationMapper {
    CourseParticipation toEntityFromRequest(CourseParticipationRequest request);
    CourseParticipationDto toDtoFromEntity(CourseParticipation courseParticipation);
}
