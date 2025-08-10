package ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto;

import ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto.CourseGradeInfoDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TermGradeOutDto {
    private Double gpa;
    private List<CourseGradeInfoDto> courses;
}