package ir.sobhan.internship.university_education_system.model.DtoOutput;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisteredStudentOutputDto {
    private Long studentId;
    private String name;
    private String studentNumber;
    private Double score;
}

