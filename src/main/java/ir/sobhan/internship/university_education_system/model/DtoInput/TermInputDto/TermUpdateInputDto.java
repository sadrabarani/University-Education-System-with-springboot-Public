package ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto;

import lombok.Data;

import java.util.Date;

@Data
public class TermUpdateInputDto {
    private String name;
    private Date startDate;
    private Date endDate;
    private Boolean open;
}
