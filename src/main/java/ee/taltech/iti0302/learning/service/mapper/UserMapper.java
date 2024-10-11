package ee.taltech.iti0302.learning.service.mapper;

import ee.taltech.iti0302.learning.controller.dto.CreateRequest;
import ee.taltech.iti0302.learning.controller.dto.UserDto;
import ee.taltech.iti0302.learning.repository.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserEntity toUserEntity(CreateRequest createRequest);
    UserDto toUserDto(UserEntity userStudentEntity);
}
