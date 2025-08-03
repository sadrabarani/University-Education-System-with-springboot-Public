import ir.sobhan.internship.university_education_system.Dao.CourseSectionRegistrationRepository;
import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGpaDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TranscriptSummaryDto;
import ir.sobhan.internship.university_education_system.model.entities.Student;
import ir.sobhan.internship.university_education_system.service.CourseSectionRegistrationService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@Slf4j
class StudentReportServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseSectionRegistrationRepository registrationRepository;

    @InjectMocks
    private CourseSectionRegistrationService registrationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetTranscriptSummary() {
        Long studentId = 1L;
        Student mockStudent = new Student();
        mockStudent.setId(studentId);

        List<TermGpaDto> mockTermGpas = List.of(
                new TermGpaDto(101L, "Fall 2024", 17.5),
                new TermGpaDto(102L, "Spring 2025", 18.0)
        );
        Double mockOverallGpa = 17.75;

        when(studentRepository.getById(studentId)).thenReturn(mockStudent);
        when(registrationRepository.calculateOverallGPA(mockStudent)).thenReturn(mockOverallGpa);
        when(registrationRepository.calculateAllTermGPAs(mockStudent)).thenReturn(mockTermGpas);

        TranscriptSummaryDto result = registrationService.getTranscriptSummary(studentId);

        log.info("Overall GPA: {}", result.getTotalGpa());
        for (TermGpaDto term : result.getTerms()) {
            log.info("Term ID: {}, Title: {}, GPA: {}", term.getTermId(), term.getTermTitle(), term.getGpa());
        }
        assertEquals(mockOverallGpa, result.getTotalGpa());
        assertEquals(mockTermGpas.size(), result.getTerms().size());
        assertEquals(mockTermGpas.get(0).getTermId(), result.getTerms().get(0).getTermId());

        verify(studentRepository, times(1)).getById(studentId);
        verify(registrationRepository, times(1)).calculateOverallGPA(mockStudent);
        verify(registrationRepository, times(1)).calculateAllTermGPAs(mockStudent);
    }
}
