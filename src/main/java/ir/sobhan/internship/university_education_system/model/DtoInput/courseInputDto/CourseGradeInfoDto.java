package ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CourseGradeInfoDto {
    private Long courseSectionId;
    private String courseTitle;
    private Integer unitCount;
    private String instructorName;
    private Double grade;
}