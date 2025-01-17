package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class FeedbackControllerTest extends AbstractIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(username = "john.doe@example.com", authorities = "STUDENT")
    void testCreateFeedback() throws Exception {
        String requestBody = """
                {
                    "rating": 5,
                    "feedbackText": "Excellent course!"
                }
                """;

        mockMvc.perform(post("/api/feedback/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.rating").value(5))
                .andExpect(jsonPath("$.feedbackText").value("Excellent course!"));
    }

    @Test
    @WithMockUser(username = "john.doe@example.com", authorities = "STUDENT")
    void testGetAllFeedbackOfACourse() throws Exception {
        mockMvc.perform(get("/api/feedback/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").isNotEmpty())
                .andExpect(jsonPath("$[0].rating").isNotEmpty())
                .andExpect(jsonPath("$[0].feedbackText").isNotEmpty());
    }

    @Test
    void testCreateFeedbackUnauthorized() throws Exception {
        String requestBody = """
                {
                    "rating": 4,
                    "feedbackText": "Good course."
                }
                """;

        mockMvc.perform(post("/api/feedback/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isForbidden());
    }

    @Test
    void testGetAllFeedbackUnauthorized() throws Exception {
        mockMvc.perform(get("/api/feedback/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isForbidden());
    }
}
