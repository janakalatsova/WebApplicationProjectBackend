package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.request.LoginRequest;
import ee.taltech.iti0302.learning.dto.response.LoginResponseDto;
import ee.taltech.iti0302.learning.dto.response.UserDto;
import ee.taltech.iti0302.learning.dto.request.UserRequest;
import ee.taltech.iti0302.learning.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/public")
@Slf4j
@Tag(name = "Authentication", description = "Endpoints for user authentication, including user registration and login.")
public class LoginController {

    private final LoginService loginService;

    @Operation(
            summary = "Add new user to the system",
            description = "Creates a new user based on the provided details."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request, invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("register")
    @ResponseStatus(CREATED)
    public UserDto createUser(
            @Parameter(description = "Details of the user to be created", required = true)
            @Valid
            @RequestBody UserRequest user) {
        log.info("User created");
        return loginService.createUser(user);
    }

    @Operation(
            summary = "User login",
            description = "Logs in the user and provides a response with a JWT token."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User logged in successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid login credentials"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("login")
    public LoginResponseDto login(
            @Parameter(description = "Login request containing username and password", required = true)
            @Valid
            @RequestBody LoginRequest request) {
        log.info("User logged in");
        return loginService.login(request);
    }
}
