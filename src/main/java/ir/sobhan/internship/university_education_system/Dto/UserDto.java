package ir.sobhan.internship.university_education_system.Dto;

import lombok.Data;

@Data
public class UserDto {
    private String username;
    private String password;
    private String name;
    private String phone;
    private String nationalId;
}
