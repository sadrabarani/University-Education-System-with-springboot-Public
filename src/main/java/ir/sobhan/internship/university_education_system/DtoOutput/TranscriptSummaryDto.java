package ir.sobhan.internship.university_education_system.DtoOutput;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
public class TranscriptSummaryDto {
    private Double totalGpa;
    private List<TermGpaDto> terms;
}

