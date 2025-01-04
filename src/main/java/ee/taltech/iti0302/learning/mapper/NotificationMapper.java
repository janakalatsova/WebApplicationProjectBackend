package ee.taltech.iti0302.learning.mapper;

import ee.taltech.iti0302.learning.dto.response.NotificationDto;
import ee.taltech.iti0302.learning.entity.Notification;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface NotificationMapper {
    @Mapping(source = "user", target = "userDto")
    NotificationDto toDtoFromEntity(Notification notification);

    List<NotificationDto> toDtoList(List<Notification> notifications);
}