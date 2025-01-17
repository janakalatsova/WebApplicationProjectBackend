package ee.taltech.iti0302.learning.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

    @Schema(description = "The name of the user", example = "John Doe")
    @Size(min = 2, max = 50)
    @NotNull
    private String name;

    @Schema(description = "The email address of the user", example = "johndoe@example.com")
    @Email
    @Size(max = 50, min = 3)
    private String email;

    @Schema(description = "The password for the user account", example = "P@ssw0rd123")
    @Size(max = 50, min = 8)
    @NotNull
    private String password;

    @Schema(description = "The role assigned to the user (e.g., ADMIN, USER)", example = "USER")
    private String role;
}
