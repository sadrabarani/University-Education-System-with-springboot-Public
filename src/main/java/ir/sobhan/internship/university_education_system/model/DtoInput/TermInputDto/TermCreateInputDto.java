package ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class TermCreateInputDto {
    @NotBlank
    private String name;

    @NotNull
    private Date startDate;

    @NotNull
    private Date endDate;

    private boolean open;
}

