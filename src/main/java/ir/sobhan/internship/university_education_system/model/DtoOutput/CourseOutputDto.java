package ir.sobhan.internship.university_education_system.model.DtoOutput;


import ir.sobhan.internship.university_education_system.model.entities.Course;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseOutputDto {
    private Long id;
    private String title;
    private int units;

    public static CourseOutputDto of(Course course) {
        return CourseOutputDto.builder()
                .id(course.getId())
                .title(course.getTitle())
                .units(course.getUnits())
                .build();
    }
}
