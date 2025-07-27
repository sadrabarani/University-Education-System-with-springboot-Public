package ir.sobhan.internship.university_education_system.DtoInput;

import ir.sobhan.internship.university_education_system.model.Instructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InstructorCreateInputDto {
    @NotBlank
    private String username;

    @NotNull
    private Instructor.Rank rank;
}
