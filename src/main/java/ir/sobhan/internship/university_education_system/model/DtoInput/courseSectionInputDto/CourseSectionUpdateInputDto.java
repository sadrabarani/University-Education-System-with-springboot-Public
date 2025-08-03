package ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CourseSectionUpdateInputDto {

    @NotNull(message = "Course ID cannot be null")
    private Long courseId;

    @NotNull(message = "Term ID cannot be null")
    private Long termId;

    @NotNull(message = "Instructor ID cannot be null")
    private Long instructorId;
}
