package ee.taltech.iti0302.learning.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Data Transfer Object for User Information")
public class UserDto {
    @Schema(description = "Id of the user", example = "1")
    private long userId;
    @Schema(description = "Name of the user", example = "Mari Maasikas")
    @NotNull
    private String name;
    @Schema(description = "Email of the user", example = "mari.maasikas@gmail.com")
    private String email;
    @Schema(description = "Password of the user", example = "godsp@ssw0rd890")
    @NotNull
    private String password;
    @Schema(description = "Role of the user", example = "teacher")
    private String role;
}
