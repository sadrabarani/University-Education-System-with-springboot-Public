package ir.sobhan.internship.university_education_system.model.DtoInput.InstructorInputDto;

import ir.sobhan.internship.university_education_system.model.entities.Instructor;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InstructorUpdateInputDto {
    @NotNull
    private Instructor.Rank rank;
}

