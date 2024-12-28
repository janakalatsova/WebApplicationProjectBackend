package ee.taltech.iti0302.learning.mapper;

import ee.taltech.iti0302.learning.dto.request.NotificationRequest;
import ee.taltech.iti0302.learning.dto.response.NotificationDto;
import ee.taltech.iti0302.learning.entity.Notification;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NotificationMapper {
    Notification toEntityFromRequest(NotificationRequest request);
    NotificationDto toDtoFromEntity (Notification notification);
    List<NotificationDto> toDtoList (List<Notification> notifications);
}
