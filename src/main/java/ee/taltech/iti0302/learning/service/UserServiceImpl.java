package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.repository.dto.CreateRequest;
import ee.taltech.iti0302.learning.repository.dto.UserDto;
import ee.taltech.iti0302.learning.repository.UserEntity;
import ee.taltech.iti0302.learning.repository.UserRepository;
import ee.taltech.iti0302.learning.repository.mapper.UserMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto createUser(UserDto user) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(user.getName());
        userEntity.setPassword(user.getPassword());
        userEntity.setEmail(user.getEmail());
        userEntity.setRole(user.getRole());
        userRepository.save(userEntity);
        return userMapper.toUserDto(userEntity);
    }

    @Override
    public List<UserDto> getAllUser(Optional<String> role) {
        return userMapper.toUserDtoList(userRepository.findAll().stream()
                .filter(user -> role.map(optionalRole -> user.getRole().equals(optionalRole)).orElse(true))
                .toList());
    }

    @Override
    public UserDto getUserById(long id) {
        final UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        return userMapper.toUserDto(userEntity);
    }

    @Override
    public UserDto updateUser(long id, UserDto userDto) {
        final UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        userEntity.setName(userDto.getName());
        userEntity.setPassword(userDto.getPassword());

        userRepository.save(userEntity);
        return userMapper.toUserDto(userEntity);
    }

    @Override
    public void deleteUser(long id) {
        final UserEntity foundUser = userRepository.findById(id)
                .orElseThrow();
        userRepository.delete(foundUser);
    }
}
