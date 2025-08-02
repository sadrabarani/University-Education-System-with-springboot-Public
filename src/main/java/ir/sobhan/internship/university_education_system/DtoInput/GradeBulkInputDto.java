package ir.sobhan.internship.university_education_system.DtoInput;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class GradeBulkInputDto {
    private Long courseSectionId;
    private List<StudentGradeDto> studentGrades;
}
