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

import java.security.Principal;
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
