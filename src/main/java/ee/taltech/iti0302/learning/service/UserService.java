package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.repository.dto.UserDto;
import ee.taltech.iti0302.learning.repository.entity.User;
import ee.taltech.iti0302.learning.repository.UserRepository;
import ee.taltech.iti0302.learning.repository.mapper.UserMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;


    public List<UserDto> getAllUser(Optional<String> role) {
        return userMapper.toUserDtoList(userRepository.findAll().stream()
                .filter(user -> role.map(optionalRole -> user.getRole().equals(optionalRole)).orElse(true))
                .toList());
    }

    public UserDto getUserById(long id) {
        final User userEntity = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        return userMapper.toUserDto(userEntity);
    }

    public UserDto updateUser(long id, UserDto userDto) {
        final User userEntity = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        userEntity.setName(userDto.getName());
        userEntity.setPassword(userDto.getPassword());

        userRepository.save(userEntity);
        return userMapper.toUserDto(userEntity);
    }

    public void deleteUser(long id) {
        final User foundUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        userRepository.delete(foundUser);
    }
}
