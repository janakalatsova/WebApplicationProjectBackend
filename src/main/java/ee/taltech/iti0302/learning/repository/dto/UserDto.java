package ee.taltech.iti0302.learning.repository.dto;


import lombok.Data;

@Data
public class UserDto {
    private long userId;
    private String name;
    private String email;
    private String password;
    private String role;
}
