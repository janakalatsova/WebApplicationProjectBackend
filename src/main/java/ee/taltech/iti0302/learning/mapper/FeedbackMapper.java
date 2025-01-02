package ee.taltech.iti0302.learning.mapper;

import ee.taltech.iti0302.learning.dto.request.FeedbackRequest;
import ee.taltech.iti0302.learning.dto.response.FeedbackDto;
import ee.taltech.iti0302.learning.entity.Feedback;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FeedbackMapper {
    Feedback toEntityFromRequest(FeedbackRequest request);
    FeedbackDto toDtoFromEntity (Feedback feedback);
    List<FeedbackDto> toDtoList (List<Feedback> feedbacks);
}
