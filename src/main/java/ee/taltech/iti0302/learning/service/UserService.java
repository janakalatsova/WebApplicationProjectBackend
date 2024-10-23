package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.repository.dto.CreateRequest;
import ee.taltech.iti0302.learning.repository.dto.UserDto;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserDto createUser(UserDto userDto);
    List<UserDto> getAllUser(Optional<String> role);
    UserDto getUserById(long userId);
    UserDto updateUser(long userId, UserDto userDto);
    void deleteUser(long userId);
}
