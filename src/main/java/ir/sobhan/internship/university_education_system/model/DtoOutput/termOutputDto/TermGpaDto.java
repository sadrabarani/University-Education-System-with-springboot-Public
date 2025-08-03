package ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TermGpaDto {
    private Long termId;
    private String termTitle;
    private Double gpa;
}