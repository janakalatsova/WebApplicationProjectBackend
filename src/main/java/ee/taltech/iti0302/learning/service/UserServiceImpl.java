package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.controller.dto.CreateRequest;
import ee.taltech.iti0302.learning.controller.dto.UserDto;
import ee.taltech.iti0302.learning.repository.UserEntity;
import ee.taltech.iti0302.learning.repository.UserRepository;
import ee.taltech.iti0302.learning.service.mapper.UserMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDto createUser(CreateRequest createRequest) {
        final UserEntity userEntity = userMapper.toUserEntity(createRequest);
        final UserEntity user = userRepository.save(userEntity);
        return userMapper.toUserDto(user);
    }

    @Override
    public List<UserDto> getAllUser(Optional<String> lastName) {
        final Iterable<UserEntity> userEntityList = userRepository.findAll();
        final List<UserEntity> filteredUsersEntity = StreamSupport.stream(userEntityList.spliterator(), false)
                .filter(student -> lastName.isEmpty())
                .toList();
        return filteredUsersEntity.stream().map(userMapper::toUserDto).toList();
    }

    @Override
    public UserDto getUserById(long id) {
        final UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        return userMapper.toUserDto(userEntity);
    }

    @Override
    public UserDto updateUser(long id, UserDto userDto) {
        final UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        userEntity.setFirstName(userDto.getFirstName());
        userEntity.setLastName(userDto.getLastName());
        userEntity.setEmail(userDto.getEmail());
        final UserEntity updatedStudentEntity = userRepository.save(userEntity);
        return userMapper.toUserDto(updatedStudentEntity);
    }

    @Override
    public ResponseStatusException deleteUser(long id) {
        final boolean exists = userRepository.existsById(id);
        if (!exists) {
            return new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        userRepository.deleteById(id);
        return new ResponseStatusException(HttpStatus.NO_CONTENT);
    }
}
