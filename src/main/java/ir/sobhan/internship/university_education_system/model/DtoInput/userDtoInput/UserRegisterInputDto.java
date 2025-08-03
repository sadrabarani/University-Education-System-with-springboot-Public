package ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class UserRegisterInputDto {

    @NotBlank
    private String username;

    @NotBlank
    @Size(min = 6)
    private String password;

    @NotBlank
    private String name;

    @NotBlank
    @Pattern(regexp = "^[0-9]{11}$", message = "Phone must be 11 digits")
    private String phoneNumber;

    @NotBlank
    @Pattern(regexp = "^[0-9]{10}$", message = "National ID must be 10 digits")
    private String nationalId;

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getNationalId() {
        return nationalId;
    }
}
