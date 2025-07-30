package ir.sobhan.internship.university_education_system.DtoOutput;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseSectionOutputDto {
    private Long id;
    private String courseTitle;
    private String instructorName;
    private String termTitle;
    private int studentCount;
}


