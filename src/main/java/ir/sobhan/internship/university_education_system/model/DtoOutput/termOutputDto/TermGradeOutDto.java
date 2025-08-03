package ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto;

import ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto.CourseGradeInfoDto;
import lombok.Data;

import java.util.List;

@Data
public class TermGradeOutDto {
    private Double gpa;
    private List<CourseGradeInfoDto> courses;
}