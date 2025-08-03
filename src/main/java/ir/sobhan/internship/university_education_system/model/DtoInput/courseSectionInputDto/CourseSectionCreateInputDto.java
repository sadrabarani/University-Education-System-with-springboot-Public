package ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CourseSectionCreateInputDto {

    @NotNull(message = "Term ID cannot be null")
    private Long termId;

    @NotNull(message = "Course ID cannot be null")
    private Long courseId;
}

