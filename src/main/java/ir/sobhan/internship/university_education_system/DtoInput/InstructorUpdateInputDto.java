package ir.sobhan.internship.university_education_system.DtoInput;

import ir.sobhan.internship.university_education_system.model.Instructor;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InstructorUpdateInputDto {
    @NotNull
    private Instructor.Rank rank;
}

