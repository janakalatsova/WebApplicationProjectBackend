package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.controller.dto.CreateRequest;
import ee.taltech.iti0302.learning.controller.dto.UserDto;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

public interface UserService {
    UserDto createUser(CreateRequest createRequest);
    List<UserDto> getAllUser(Optional<String> lastName);
    UserDto getUserById(long id);
    UserDto updateUser(long id, UserDto userDto);
    ResponseStatusException deleteUser(long id);
}
