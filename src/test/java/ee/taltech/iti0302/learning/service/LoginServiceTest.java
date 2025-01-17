package ee.taltech.iti0302.learning.service;

import com.jayway.jsonpath.spi.mapper.MappingException;
import ee.taltech.iti0302.learning.dto.request.LoginRequest;
import ee.taltech.iti0302.learning.dto.request.UserRequest;
import ee.taltech.iti0302.learning.dto.response.LoginResponseDto;
import ee.taltech.iti0302.learning.dto.response.UserDto;
import ee.taltech.iti0302.learning.entity.User;
import ee.taltech.iti0302.learning.mapper.UserMapper;
import ee.taltech.iti0302.learning.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.persistence.EntityNotFoundException;
import org.assertj.core.util.VisibleForTesting;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.crypto.SecretKey;

import java.util.Date;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginServiceTest {

    @InjectMocks
    private LoginService loginService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private NotificationService notificationService;

    @Mock
    private SecretKey key;

//    @VisibleForTesting
//    private String generateToken(User user) {
//        return Jwts.builder().subject(user.getEmail())
//                .claims(Map.of(
//                        "user-id", user.getUserId(),
//                        "role", user.getRole()
//                ))
//                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
//                .signWith(key)
//                .compact();
//    }

    @Test
    void createUser_success() {
        // Arrange
        UserRequest userRequest = new UserRequest();
        userRequest.setName("Test User");
        userRequest.setPassword("password");

        User user = new User();
        user.setUserId(1L);

        UserDto userDto = new UserDto();

        when(userMapper.toEntityFromRequest(userRequest)).thenReturn(user);
        when(userMapper.toUserDto(user)).thenReturn(userDto);
        when(passwordEncoder.encode(userRequest.getPassword())).thenReturn("encodedPassword");

        // Act
        UserDto result = loginService.createUser(userRequest);

        // Assert
        assertNotNull(result);
        assertEquals(userDto, result);
    }

    @Test
    void createUser_shouldThrowExceptionWhenMappingFails() {
        // Arrange
        UserRequest userRequest = new UserRequest();
        userRequest.setName("Test User");
        userRequest.setPassword("password");

        when(userMapper.toEntityFromRequest(userRequest)).thenThrow(new MappingException("Mapping failed")); // Ошибка маппинга

        // Act & Assert
        assertThrows(MappingException.class, () -> loginService.createUser(userRequest));
    }



//    @Test
//    void login_success() {
//        // Arrange
//        LoginRequest request = new LoginRequest();
//        request.setEmail("test@example.com");
//        request.setPassword("password");
//
//        User user = new User();
//        user.setEmail("test@example.com");
//        user.setPassword("password");
//        user.setUserId(1L);
//        user.setRole("USER");
//
//        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.of(user));
//        when(passwordEncoder.matches(request.getPassword(), user.getPassword())).thenReturn(true);
//
//        // Act
//        LoginResponseDto response = loginService.login(request);
//
//        // Assert
//        assertNotNull(response);
//        assertEquals("USER", response.getRole());
//        assertNotNull(response.getToken());
//    }

    @Test
    void login_userNotFound() {
        // Arrange
        LoginRequest request = new LoginRequest();
        request.setEmail("notfound@example.com");

        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> loginService.login(request));
        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void login_invalidPassword() {
        // Arrange
        LoginRequest request = new LoginRequest();
        request.setEmail("test@example.com");
        request.setPassword("wrongPassword");

        User user = new User();
        user.setPassword("encodedPassword");

        when(userRepository.findByEmail(request.getEmail())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(request.getPassword(), user.getPassword())).thenReturn(false);

        // Act & Assert
        BadCredentialsException exception = assertThrows(BadCredentialsException.class,
                () -> loginService.login(request));
        assertEquals("Invalid password", exception.getMessage());
    }
}
