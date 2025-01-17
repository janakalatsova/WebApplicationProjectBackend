package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.response.UserDto;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.repository.UserRepository;
import ee.taltech.iti0302.learning.mapper.UserMapper;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;


    @Test
    void deleteUser_success() {
        // Arrange
        long userId = 1L;
        User user = new User();
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // Act
        userService.deleteUser(userId);

        // Assert
        verify(userRepository, times(1)).delete(user);
    }

    @Test
    void deleteUser_userNotFound() {
        // Arrange
        long userId = 1L;
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> userService.deleteUser(userId));
    }

    @Test
    void getAllUser_withRole() {
        // Arrange
        String role = "ADMIN";
        User user = new User();
        user.setRole(role);
        UserDto userDto = new UserDto();
        userDto.setRole(role);

        when(userRepository.findAll()).thenReturn(List.of(user));
        when(userMapper.toUserDtoList(List.of(user))).thenReturn(List.of(userDto));

        // Act
        List<UserDto> result = userService.getAllUser(Optional.of(role));

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(userDto, result.get(0));
    }


    @Test
    void getAllUser_withoutRole() {
        // Arrange
        User user = new User();
        UserDto userDto = new UserDto();

        when(userRepository.findAll()).thenReturn(List.of(user));
        when(userMapper.toUserDtoList(List.of(user))).thenReturn(List.of(userDto));

        // Act
        List<UserDto> result = userService.getAllUser(Optional.empty());

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(userDto, result.get(0));
    }

}
