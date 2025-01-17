package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.dto.response.NotificationDto;
import ee.taltech.iti0302.learning.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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

    @Operation(
            summary = "Get notifications for a user",
            description = "Fetches the list of notifications for the specified user."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notifications retrieved successfully",
                    content = @Content(schema = @Schema(implementation = NotificationDto.class))),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping("/{userId}")
    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    public List<NotificationDto> getUsersNotifications(
            @Parameter(description = "User ID to fetch notifications for", required = true)
            @PathVariable long userId) {
        log.info("Request received to get notifications for user with ID: {}", userId);
        List<NotificationDto> notifications = notificationService.getUsersNotifications(userId);
        log.info("Retrieved {} notifications for user with ID: {}", notifications.size(), userId);
        return notifications;
    }

    @Operation(
            summary = "Mark notification as read",
            description = "Marks a notification as read for the user."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notification marked as read", content = @Content),
            @ApiResponse(responseCode = "404", description = "Notification not found", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PutMapping("{notificationId}")
    @PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
    public void readNotification(@Parameter(description = "Notification ID to mark as read", required = true)
                                 @PathVariable long notificationId) {
        log.info("Request received to mark notification with ID: {} as read", notificationId);
        notificationService.readNotification(notificationId);
        log.info("Notification with ID: {} marked as read", notificationId);
    }
}
