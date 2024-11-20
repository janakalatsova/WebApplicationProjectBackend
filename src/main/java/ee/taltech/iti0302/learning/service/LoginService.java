package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.repository.UserRepository;
import ee.taltech.iti0302.learning.repository.dto.LoginRequest;
import ee.taltech.iti0302.learning.repository.dto.LoginResponseDto;
import ee.taltech.iti0302.learning.repository.dto.UserDto;
import ee.taltech.iti0302.learning.repository.dto.UserRequest;
import ee.taltech.iti0302.learning.repository.entity.User;
import ee.taltech.iti0302.learning.repository.mapper.UserMapper;
import io.jsonwebtoken.Jwts;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class LoginService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final SecretKey key;

    public UserDto createUser(UserRequest user) {
        User userEntity = userMapper.toEntityFromRequest(user);
        userEntity.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(userEntity);
        return userMapper.toUserDto(userEntity);
    }

    public LoginResponseDto login(LoginRequest request) {
        User user = userRepository.findFirstByEmail(request.getEmail()).orElseThrow(() -> new EntityNotFoundException("User not found"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid password");
        }
        String token = generateToken(user);
        String role = user.getRole();
        return new LoginResponseDto(token, role);
    }

    private String generateToken(User user) {
        return Jwts.builder().subject(user.getEmail())
                .claims(Map.of(
                        "user-id", user.getUserId(),
                        "role", user.getRole()
                ))
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(key)
                .compact();
    }

}
