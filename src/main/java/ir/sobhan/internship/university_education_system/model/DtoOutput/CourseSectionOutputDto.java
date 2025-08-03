package ir.sobhan.internship.university_education_system.model.DtoOutput;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseSectionOutputDto {
    private Long id;
    private String courseTitle;
    private String instructorName;
    private String termTitle;
    private Date startDate;
    private int studentCount;
}


