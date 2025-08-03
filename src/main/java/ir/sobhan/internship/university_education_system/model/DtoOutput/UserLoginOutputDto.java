package ir.sobhan.internship.university_education_system.model.DtoOutput;


import lombok.Data;

@Data
public class UserLoginOutputDto {
    private String token;

    public UserLoginOutputDto(String token) {
        this.token = token;
    }
}
