package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class TimetableControllerTest extends AbstractIntegrationTest {
    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testGetTimetableForCourse() throws Exception {
        mockMvc.perform(get("/api/timetable/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.course.id").value(1))
                .andExpect(jsonPath("$.start").value("10:00:00"))
                .andExpect(jsonPath("$.end").value("12:00:00"));
    }

    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testCreateTimetableEntry() throws Exception {
        String requestBody = """
                {
                  "start": "07:00:00",
                  "end": "12:00:00",
                  "dayOfWeek": "Monday",
                  "duration": 7
                }
                """;

        mockMvc.perform(post("/api/timetable/2")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.course.id").value(2))
                .andExpect(jsonPath("$.start").value("07:00:00"))
                .andExpect(jsonPath("$.end").value("12:00:00"));
    }

    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testUpdateTimetableEntry() throws Exception {
        String requestBody = """
                {
                  "start": "11:00:00",
                  "end": "12:00:00",
                  "dayOfWeek": "Monday",
                  "duration": 7
                }
                """;

        mockMvc.perform(put("/api/timetable/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.course.id").value(1))
                .andExpect(jsonPath("$.start").value("11:00:00"))
                .andExpect(jsonPath("$.end").value("12:00:00"));
    }

    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testDeleteTimetableEntry() throws Exception {
        mockMvc.perform(delete("/api/timetable/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    void testUnauthorizedAccess() throws Exception {
        mockMvc.perform(get("/api/timetable/1"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "john.doe@example.com", authorities = "STUDENT")
    void testForbiddenAccessToTimetableModification() throws Exception {
        String requestBody = """
                {
                    "date": "2025-01-25",
                    "startTime": "14:00",
                    "endTime": "16:00",
                    "location": "Room 202"
                }
                """;

        mockMvc.perform(put("/api/timetable/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isForbidden());
    }
}
