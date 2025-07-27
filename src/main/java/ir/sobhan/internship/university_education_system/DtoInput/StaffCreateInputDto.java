package ir.sobhan.internship.university_education_system.DtoInput;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StaffCreateInputDto {

    @NotBlank
    private String username;

    @NotBlank
    private String staffCode;
}

