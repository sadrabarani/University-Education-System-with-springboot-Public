package ir.sobhan.internship.university_education_system.DtoInput;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GradeInputDto {
    private Long courseSectionId;
    private Long studentId;
    private Double grade;
}

