package ee.taltech.iti0302.learning.repository.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

    @Schema(description = "The name of the user", example = "John Doe")
    @NotBlank
    private String name;

    @Schema(description = "The email address of the user", example = "johndoe@example.com")
    @Email
    @NotBlank
    private String email;

    @Schema(description = "The password for the user account", example = "P@ssw0rd123")
    @NotBlank
    private String password;

    @Schema(description = "The role assigned to the user (e.g., ADMIN, USER)", example = "USER")
    @NotBlank
    private String role;
}
