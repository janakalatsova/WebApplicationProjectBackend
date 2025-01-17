package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.dto.response.NotificationDto;
import ee.taltech.iti0302.learning.service.NotificationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.method.P;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/notification")
@Slf4j
@Tag(name = "Notification", description = "APIs for managing notifications")
public class NotificationController {
    private final NotificationService notificationService;

    @GetMapping()
    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    public List<NotificationDto> getUsersNotifications(Principal principal) {
        return notificationService.getUsersNotifications(principal.getName());
    }

    @PutMapping("{notificationId}")
    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    public void readNotification(@PathVariable long notificationId) {
        notificationService.readNotification(notificationId);
    }
}
