package ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto;

import ir.sobhan.internship.university_education_system.model.entities.Student;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.util.Date;

@Data
public class StudentCreateInputDto {
    @NotBlank
    private String username;

    @NotBlank
    private String studentId;

    @NotNull
    private Student.Degree degree;

    @NotNull
    @PastOrPresent
    private Date startDate;
}