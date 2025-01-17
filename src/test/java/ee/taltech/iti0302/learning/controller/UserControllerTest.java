package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.AbstractIntegrationTest;
import ee.taltech.iti0302.learning.dto.response.UserDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


public class UserControllerTest extends AbstractIntegrationTest {

    @WithMockUser(username = "1", authorities = "STUDENT")
    @Test
    void testGetAllUsersSuccess() throws Exception {
        mockMvc.perform(get("/api/users")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").exists())
                .andExpect(jsonPath("$[0].email").exists());
    }

    @WithMockUser(username = "1", authorities = "STUDENT")
    @Test
    void testGetUserByIdSuccess() throws Exception {
        mockMvc.perform(get("/api/users/3")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.email").exists());
    }

    @WithMockUser(username = "1", authorities = "STUDENT")
    @Test
    void testGetUserByIdNotFound() throws Exception {
        mockMvc.perform(get("/api/users/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @WithMockUser(username = "2", authorities = "ADMIN")
    @Test
    void testUpdateUserSuccess() throws Exception {
        var userUpdate = new UserDto();
        userUpdate.setName("Updated User");
        userUpdate.setEmail("updated@example.com");

        mockMvc.perform(put("/api/users/3")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Updated User\",\"password\": \"updatedpass\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated User"))
                .andExpect(jsonPath("$.password").value("updatedpass"));
    }

    @WithMockUser(username = "2", authorities = "ADMIN")
    @Test
    void testUpdateUserInvalidData() throws Exception {
        mockMvc.perform(put("/api/users/3")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"invalidField\": \"value\" }"))
                .andExpect(status().isBadRequest());
    }

    @WithMockUser(username = "2", authorities = "ADMIN")
    @Test
    void testDeleteUserSuccess() throws Exception {
        mockMvc.perform(delete("/api/users/3"))
                .andExpect(status().isNoContent());
    }

    @WithMockUser(username = "2", authorities = "ADMIN")
    @Test
    void testDeleteUserNotFound() throws Exception {
        mockMvc.perform(delete("/api/users/999"))
                .andExpect(status().isNotFound());
    }
}
