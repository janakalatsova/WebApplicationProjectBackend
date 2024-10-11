package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.controller.dto.CreateRequest;
import ee.taltech.iti0302.learning.controller.dto.UserDto;
import ee.taltech.iti0302.learning.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/users")
public class LearningController {
    private final UserService userService;

    public LearningController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto createUser(@RequestBody CreateRequest createRequest) {
        return userService.createUser(createRequest);
    }

    @GetMapping
    public List<UserDto> getAllUser(@RequestParam Optional<String> lastName) {
        return userService.getAllUser(lastName);
    }

    @GetMapping("/{id}")
    public UserDto getUserById(@RequestParam long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable long id, @RequestBody UserDto userDto) {
        return userService.updateUser(id, userDto);
    }

    @DeleteMapping("/{id}")
    public ResponseStatusException deleteUser(@PathVariable int id) {
        return userService.deleteUser(id);
    }
}
