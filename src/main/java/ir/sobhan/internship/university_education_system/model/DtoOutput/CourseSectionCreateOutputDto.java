package ir.sobhan.internship.university_education_system.model.DtoOutput;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseSectionCreateOutputDto {
    private Long id;
    private String courseTitle;
    private String instructorFullName;
    private String termName;
    private Date termStartDate;
}

