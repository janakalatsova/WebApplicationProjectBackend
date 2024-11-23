package ee.taltech.iti0302.learning.repository.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginRequest {

    @Schema(description = "The email address of the user", example = "user@example.com")
    private String email;

    @Schema(description = "The password associated with the email", example = "password123")
    private String password;
}
