package ee.taltech.iti0302.learning.repository.mapper;

import ee.taltech.iti0302.learning.repository.dto.UserDto;
import ee.taltech.iti0302.learning.repository.UserEntity;
import ee.taltech.iti0302.learning.repository.dto.UserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    UserDto toUserDto(UserEntity userStudentEntity);
    List<UserDto> toUserDtoList(List<UserEntity> users);
    UserEntity toEntityFromRequest(UserRequest request);
}
