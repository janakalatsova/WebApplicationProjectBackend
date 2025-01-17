package ee.taltech.iti0302.learning.controller;


import ee.taltech.iti0302.learning.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class CourseParticipationControllerTest extends AbstractIntegrationTest {
    @Test
    @WithMockUser(username = "john.doe@example.com", authorities = "STUDENT")
    void testCreateCourseParticipation() throws Exception {
        mockMvc.perform(post("/api/course_participation/2")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.course.id").value(2))
                .andExpect(jsonPath("$.user.email").value("john.doe@example.com"));
    }

    @Test
    @WithMockUser(username = "john.doe@example.com", authorities = "STUDENT")
    void testGetAllCoursesByUser() throws Exception {
        mockMvc.perform(get("/api/course_participation")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").isNotEmpty())
                .andExpect(jsonPath("$[0].name").isNotEmpty())
                .andExpect(jsonPath("$[0].description").isNotEmpty());
    }

}
