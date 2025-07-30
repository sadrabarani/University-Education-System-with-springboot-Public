package ir.sobhan.internship.university_education_system.DtoOutput;

import lombok.Data;

import java.util.Date;

@Data
public class TermOutputDto {
    private Long id;
    private String title;
    private Date startDate;
    private Date endDate;
    private boolean open;
}

