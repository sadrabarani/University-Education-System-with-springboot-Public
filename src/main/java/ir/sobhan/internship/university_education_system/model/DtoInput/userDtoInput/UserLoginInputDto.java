package ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class UserLoginInputDto {

    @NotBlank
    private String username;

    @NotBlank
    private String password;

}
