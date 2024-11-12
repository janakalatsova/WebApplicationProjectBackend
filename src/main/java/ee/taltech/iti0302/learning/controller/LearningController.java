package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.repository.dto.UserDto;
import ee.taltech.iti0302.learning.repository.dto.UserRequest;
import ee.taltech.iti0302.learning.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class LearningController {
    private final UserService userService;

    @GetMapping("/wow/hello")
    public String hello() {
        return "hello world!";
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public UserDto createUser(@RequestBody UserRequest user) {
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
}
