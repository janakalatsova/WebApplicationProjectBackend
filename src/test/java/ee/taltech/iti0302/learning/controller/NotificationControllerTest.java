package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class NotificationControllerTest extends AbstractIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    /**
     * Test retrieving notifications for a user.
     * Assumes a user with ID 1 exists and has notifications in the database.
     */
    @Test
    @WithMockUser(username = "john.doe@example.com", authorities = "STUDENT")
    void testGetUsersNotifications() throws Exception {
        mockMvc.perform(get("/api/notification/3")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").isNotEmpty())
                .andExpect(jsonPath("$[0].id").isNotEmpty())
                .andExpect(jsonPath("$[0].message").isNotEmpty())
                .andExpect(jsonPath("$[0].status").isBoolean());
    }

    /**
     * Test marking a notification as read.
     * Assumes a notification with ID 1 exists in the database.
     */
    @Test
    @WithMockUser(username = "john.doe@example.com", authorities = "STUDENT")
    void testReadNotification() throws Exception {
        mockMvc.perform(put("/api/notification/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/notification/3")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value(true));
    }
}
