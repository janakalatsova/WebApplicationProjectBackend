package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.response.UserDto;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.repository.UserRepository;
import ee.taltech.iti0302.learning.mapper.UserMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    public static final String USER_NOT_FOUND = "User not found";
    private final UserRepository userRepository;
    private final UserMapper userMapper;


    public List<UserDto> getAllUser(Optional<String> role) {
        return userMapper.toUserDtoList(userRepository.findAll().stream()
                .filter(user -> role.map(optionalRole -> user.getRole().equals(optionalRole)).orElse(true))
                .toList());
    }

    public void deleteUser(long id) {
        final User foundUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(USER_NOT_FOUND));
        userRepository.delete(foundUser);
    }
}
