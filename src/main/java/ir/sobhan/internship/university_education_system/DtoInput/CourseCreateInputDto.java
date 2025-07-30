package ir.sobhan.internship.university_education_system.DtoInput;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class CourseCreateInputDto {
    @NotBlank
    private String title;

    @Min(1)
    private int units;
}

