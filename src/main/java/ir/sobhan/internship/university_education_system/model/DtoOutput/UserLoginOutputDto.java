package ir.sobhan.internship.university_education_system.model.DtoOutput;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserLoginOutputDto {
    private String token;

    public static UserLoginOutputDto of(String token) {
        return new UserLoginOutputDto(token);
    }
}
