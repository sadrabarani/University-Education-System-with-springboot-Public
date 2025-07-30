package ir.sobhan.internship.university_education_system.DtoInput;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CourseSectionCreateInputDto {
    @NotNull
    private Long courseId;

    @NotNull
    private Long termId;

    @NotNull
    private Long instructorId;
}

