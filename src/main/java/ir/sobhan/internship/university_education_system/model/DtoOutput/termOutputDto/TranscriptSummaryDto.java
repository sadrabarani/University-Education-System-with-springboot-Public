package ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TranscriptSummaryDto {
    private Double totalGpa;
    private List<TermGpaDto> terms;
}

