package ee.taltech.iti0302.learning.repository.dto;

import lombok.Data;

@Data
public class CreateRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String role;
}
