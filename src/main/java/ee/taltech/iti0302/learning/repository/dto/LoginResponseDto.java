package ee.taltech.iti0302.learning.repository.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDto {

    @Schema(description = "The JWT token returned upon successful login", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX2lkIjoxMjM0NTY3ODkwfQ.S3kr3tT0k3n")
    private String token;

    @Schema(description = "The role of the user in the system", example = "USER")
    private String role;
}
