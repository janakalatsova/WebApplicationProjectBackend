package ee.taltech.iti0302.learning.mapper;

import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.dto.response.UserDto;
import ee.taltech.iti0302.learning.dto.request.UserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {
    UserDto toUserDto(User userStudentEntity);
    List<UserDto> toUserDtoList(List<User> users);
    User toEntityFromRequest(UserRequest request);
}
