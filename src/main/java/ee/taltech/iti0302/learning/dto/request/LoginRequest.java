package ee.taltech.iti0302.learning.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginRequest {

    @Schema(description = "The email address of the user", example = "user@example.com")
    @Email
    @Size(max = 50, min = 3)
    private String email;

    @Schema(description = "The password associated with the email", example = "password123")
    @Size(max = 50, min = 8)
    private String password;
}
