package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.repository.dto.LoginRequest;
import ee.taltech.iti0302.learning.repository.dto.LoginResponseDto;
import ee.taltech.iti0302.learning.repository.dto.UserDto;
import ee.taltech.iti0302.learning.repository.dto.UserRequest;
import ee.taltech.iti0302.learning.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;


import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/public")
@Slf4j
public class LoginController {
    private final LoginService loginService;

    @Operation(
            summary = "Add new user to the system",
            description = "Creates a new user based on the provided details"
    )
    @ApiResponse(responseCode = "201", description = "User created successfully")
    @PostMapping("register")
    @ResponseStatus(CREATED)

    public UserDto createUser(@RequestBody UserRequest user) {
        log.info("User created");
        return loginService.createUser(user);
    }
    @PostMapping("login")
    public LoginResponseDto login(@RequestBody LoginRequest request) {
        log.info("User logged in");
        return loginService.login(request);
    }
}
