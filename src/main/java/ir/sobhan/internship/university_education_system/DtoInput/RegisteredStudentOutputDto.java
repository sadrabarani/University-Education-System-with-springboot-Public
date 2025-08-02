package ir.sobhan.internship.university_education_system.DtoInput;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisteredStudentOutputDto {
    private Long studentId;
    private String name;
    private String studentNumber;
    private Double score;
}

