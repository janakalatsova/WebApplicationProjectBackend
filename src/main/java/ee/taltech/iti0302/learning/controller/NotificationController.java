package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.request.FeedbackRequest;
import ee.taltech.iti0302.learning.dto.request.NotificationRequest;
import ee.taltech.iti0302.learning.dto.response.NotificationDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/notification")
@Slf4j
@Tag(name = "Notification", description = "APIs for managing notifications")
public class NotificationController {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationDto createNotification(@RequestBody @Valid NotificationRequest notification) {
        //TODO figure out how notifications are created(probably notifications appear when user has made its account,
        //TODO started participating in a course, or after leaving feedback?
        return null;
    }

    @GetMapping("userId")
    public List<NotificationDto> getUsersNotifications(@PathVariable long userId) {
        return null;
        //TODO

    }
}
