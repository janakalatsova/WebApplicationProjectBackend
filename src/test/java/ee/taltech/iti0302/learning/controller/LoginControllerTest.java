package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class LoginControllerTest extends AbstractIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testRegisterUserSuccess() throws Exception {
        String requestBody = """
                {
                    "name": "testuser2",
                    "email": "testuser2@example.com",
                    "password": "password123",
                    "role": "STUDENT"
                }
                """;

        mockMvc.perform(post("/api/public/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("testuser2"))
                .andExpect(jsonPath("$.email").value("testuser2@example.com"))
                .andExpect(jsonPath("$.role").value("STUDENT"));

    }

    @Test
    void testRegisterUserInvalidData() throws Exception {
        String requestBody = """
                {
                    "name": "",
                    "password": "short",
                    "email": "invalid-email",
                    "role": "TEACHER"
                }
                """;

        mockMvc.perform(post("/api/public/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testLoginUserSuccess() throws Exception {
        String registerRequestBody = """
                {
                    "name": "testuser",
                    "email": "testuser@example.com",
                    "password": "password123",
                    "role": "TEACHER"
                }
                """;

        mockMvc.perform(post("/api/public/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerRequestBody))
                .andExpect(status().isCreated());

        String loginRequestBody = """
                {
                    "email": "testuser@example.com",
                    "password": "password123"
                }
                """;

        mockMvc.perform(post("/api/public/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginRequestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists());
    }

    @Test
    void testLoginUserInvalidCredentials() throws Exception {
        String requestBody = """
                {
                    "email": "invaliduser",
                    "password": "wrongpassword"
                }
                """;

        mockMvc.perform(post("/api/public/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }
}

