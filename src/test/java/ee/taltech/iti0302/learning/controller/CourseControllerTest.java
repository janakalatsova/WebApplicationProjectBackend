package ee.taltech.iti0302.learning.controller;


import ee.taltech.iti0302.learning.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


public class CourseControllerTest extends AbstractIntegrationTest {
    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testCreateCourseSuccess() throws Exception {
        String requestBody = """
            {
                "name": "testcourse",
                "description": "test course description",
                "category": "test course category"
            }
            """;

        mockMvc.perform(post("/api/courses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("testcourse"))
                .andExpect(jsonPath("$.description").value("test course description"))
                .andExpect(jsonPath("$.category").value("test course category"));
    }

    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testGetCourseById() throws Exception {

        mockMvc.perform(get("/api/courses/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Introduction to Testing"))
                .andExpect(jsonPath("$.description").value("A beginner's guide to testing."))
                .andExpect(jsonPath("$.category").value("Software Engineering"));
    }

    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testGetAllCourses() throws Exception {

        mockMvc.perform(get("/api/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

    }

    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testUpdateCourse() throws Exception {
        String requestBody = """
            {
                "name": "newcourse",
                "description": "new course description",
                "category": "new course category"
            }
            """;
        mockMvc.perform(put("/api/courses/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("newcourse"))
                .andExpect(jsonPath("$.description").value("new course description"))
                .andExpect(jsonPath("$.category").value("new course category"));

    }

    @Test
    @WithMockUser(username = "jane.smith@example.com", authorities = "TEACHER")
    void testDeleteCourse() throws Exception {

        mockMvc.perform(delete("/api/courses/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/courses/1"))
                .andExpect(status().isNotFound());

    }
    @Test
    @WithMockUser(username = "teacher@example.com", authorities = {"TEACHER"})
    void testGetCoursesWithCategoryFilter() throws Exception {
        mockMvc.perform(get("/api/courses/filter")
                        .param("category", "Software Engineering")
                        .param("page", "0")
                        .param("size", "5")
                        .param("sortBy", "name")
                        .param("sortDirection", "ASC")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.pageNumber").value(0))
                .andExpect(jsonPath("$.totalPages").isNotEmpty())
                .andExpect(jsonPath("$.content[0].category").value("Software Engineering"));
    }

    @Test
    @WithMockUser(username = "student@example.com", authorities = {"STUDENT"})
    void testGetCoursesWithNameFilter() throws Exception {
        mockMvc.perform(get("/api/courses/filter")
                        .param("name", "Advanced Testing")
                        .param("page", "0")
                        .param("size", "3")
                        .param("sortBy", "id")
                        .param("sortDirection", "DESC")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.pageNumber").value(0))
                .andExpect(jsonPath("$.content[0].name").value("Advanced Testing"));
    }

    @Test
    @WithMockUser(username = "student@example.com", authorities = {"STUDENT"})
    void testPaginationWithNoFilters() throws Exception {
        mockMvc.perform(get("/api/courses/filter")
                        .param("page", "1")
                        .param("size", "2")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.pageNumber").value(1))
                .andExpect(jsonPath("$.totalPages").isNotEmpty());
    }

    @Test
    @WithMockUser(username = "teacher@example.com", authorities = {"TEACHER"})
    void testInvalidPageSize() throws Exception {
        mockMvc.perform(get("/api/courses/filter")
                        .param("page", "0")
                        .param("size", "150")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(username = "teacher@example.com", authorities = {"TEACHER"})
    void testInvalidSortField() throws Exception {
        mockMvc.perform(get("/api/courses/filter")
                        .param("sortBy", "unknownField")
                        .param("page", "0")
                        .param("size", "10")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(username = "student@example.com", authorities = {"STUDENT"})
    void testNoResults() throws Exception {
        mockMvc.perform(get("/api/courses/filter")
                        .param("category", "NonExistentCategory")
                        .param("page", "0")
                        .param("size", "5")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isEmpty())
                .andExpect(jsonPath("$.pageNumber").value(0))
                .andExpect(jsonPath("$.totalElements").value(0));
    }
}
