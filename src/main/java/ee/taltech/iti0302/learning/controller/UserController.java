package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.response.UserDto;
import ee.taltech.iti0302.learning.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "User management APIs")
@Slf4j
public class UserController {

    private final UserService userService;

    @Operation(
            summary = "Retrieve all users",
            description = "Fetch all users, optionally filtered by their role."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved users"),
            @ApiResponse(responseCode = "400", description = "Invalid role filter")
    })
    @GetMapping
    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    public List<UserDto> getAllUser(
            @Parameter(description = "Role filter to retrieve users by role")
            @RequestParam Optional<String> role) {
        log.info("Request received to get all users with role filter: {}", role.orElse("None"));
        List<UserDto> users = userService.getAllUser(role);
        log.info("Retrieved {} users", users.size());
        return users;
    }

    @Operation(
            summary = "Retrieve a user by ID",
            description = "Fetch a specific user based on their ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved user"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    public UserDto getUserById(
            @Parameter(description = "ID of the user to retrieve", required = true)
            @PathVariable long id) {
        log.info("Request received to get user with ID: {}", id);
        UserDto user = userService.getUserById(id);
        log.info("Retrieved user: {}", user);
        return user;
    }

    @Operation(
            summary = "Update a user",
            description = "Update the details of a user with the given ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User updated successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "400", description = "Invalid user data")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    public UserDto updateUser(
            @Parameter(description = "ID of the user to update", required = true)
            @PathVariable long id,
            @Parameter(description = "Updated user data", required = true)
            @Valid @RequestBody UserDto userDto) {
        log.info("Request received to update user with ID: {}. New data: {}", id, userDto);
        UserDto updatedUser = userService.updateUser(id, userDto);
        log.info("User updated successfully with ID: {}", id);
        return updatedUser;
    }

    @Operation(
            summary = "Delete a user",
            description = "Delete a user from the system based on the given ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "User deleted successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public void deleteUser(
            @Parameter(description = "ID of the user to delete", required = true)
            @PathVariable long id) {
        log.info("Request received to delete user with ID: {}", id);
        userService.deleteUser(id);
        log.info("User deleted successfully with ID: {}", id);
    }
}
