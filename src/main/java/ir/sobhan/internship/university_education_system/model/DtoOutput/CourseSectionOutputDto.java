package ir.sobhan.internship.university_education_system.model.DtoOutput;


import ir.sobhan.internship.university_education_system.model.entities.CourseSection;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseSectionOutputDto {
    private Long id;
    private String courseTitle;
    private String instructorName;
    private String termTitle;
    private Date startDate;
    private int studentCount;

    public static CourseSectionOutputDto of(CourseSection section) {
        return CourseSectionOutputDto.builder()
                .courseTitle(section.getCourse().getTitle())
                .id(section.getId())
                .termTitle(section.getTerm().getTitle())
                .startDate(section.getTerm().getStartDate())
                .studentCount(section.getRegistrations() != null ? section.getRegistrations().size() : 0)
                .instructorName(section.getInstructor().getUser().getName())
                .build();
    }
}


