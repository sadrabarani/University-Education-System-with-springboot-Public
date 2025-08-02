package ir.sobhan.internship.university_education_system.DtoOutput;

import ir.sobhan.internship.university_education_system.DtoInput.CourseGradeInfoDto;
import lombok.Data;

import java.util.List;

@Data
public class TermGradeOutDto {
    private Double gpa;
    private List<CourseGradeInfoDto> courses;
}