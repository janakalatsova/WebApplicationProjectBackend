package ee.taltech.iti0302.learning.repository.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

    @Schema(description = "The name of the user", example = "John Doe")
    private String name;

    @Schema(description = "The email address of the user", example = "johndoe@example.com")
    private String email;

    @Schema(description = "The password for the user account", example = "P@ssw0rd123")
    private String password;

    @Schema(description = "The role assigned to the user (e.g., ADMIN, USER)", example = "USER")
    private String role;
}
