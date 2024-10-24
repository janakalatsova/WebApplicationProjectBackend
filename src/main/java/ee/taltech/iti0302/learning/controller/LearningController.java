package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.repository.dto.CreateRequest;
import ee.taltech.iti0302.learning.repository.dto.UserDto;
import ee.taltech.iti0302.learning.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping(value = "/api/users")
public class LearningController {
    private final UserService userService;

    public LearningController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/wow/hello")
    public String hello() {
        return "hello world!";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto createUser(@RequestBody UserDto user) {
        return userService.createUser(user);
    }

    @GetMapping
    public List<UserDto> getAllUser(@RequestParam Optional<String> role) {
        return userService.getAllUser(role);
    }

    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable long id, @RequestBody UserDto userDto) {
        return userService.updateUser(id, userDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteUser(@PathVariable long id) {
        userService.deleteUser(id);
    }

    @ExceptionHandler(NoSuchElementException.class)
    private ResponseEntity<String> handleResourceNotFound(NoSuchElementException ex) {
        return ResponseEntity.status(NOT_FOUND).body(ex.getMessage());
    }
}
