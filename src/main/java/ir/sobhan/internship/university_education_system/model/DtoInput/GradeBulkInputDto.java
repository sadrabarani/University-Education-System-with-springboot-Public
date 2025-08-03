package ir.sobhan.internship.university_education_system.model.DtoInput;

import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentGradeDto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class GradeBulkInputDto {
    private Long courseSectionId;
    private List<StudentGradeDto> studentGrades;
}
