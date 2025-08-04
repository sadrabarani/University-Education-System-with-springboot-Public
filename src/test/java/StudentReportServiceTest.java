import ir.sobhan.internship.university_education_system.Dao.CourseSectionRegistrationRepository;
import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGpaDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TranscriptSummaryDto;
import ir.sobhan.internship.university_education_system.model.entities.Student;
import ir.sobhan.internship.university_education_system.model.entities.User;
import ir.sobhan.internship.university_education_system.service.CourseSectionRegistrationService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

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
        // Mock data
        String studentUsername = "test_student";
        Long studentId = 1L;

        User mockUser = new User();
        mockUser.setUsername(studentUsername);

        Student mockStudent = new Student();
        mockStudent.setId(studentId);
        mockStudent.setUser(mockUser);

        List<TermGpaDto> mockTermGpas = List.of(
                new TermGpaDto(101L, "Fall 2024", 17.5),
                new TermGpaDto(102L, "Spring 2025", 18.0)
        );
        Double mockOverallGpa = 17.75;

        // Mock repository calls to use the username
        when(studentRepository.findByUserUsername(studentUsername)).thenReturn(Optional.of(mockStudent));
        when(registrationRepository.calculateOverallGPA(mockStudent)).thenReturn(mockOverallGpa);
        when(registrationRepository.calculateAllTermGPAs(mockStudent)).thenReturn(mockTermGpas);

        // Call the service method with the correct username
        TranscriptSummaryDto result = registrationService.getTranscriptSummary(studentUsername);

        // Assertions
        assertEquals(mockOverallGpa, result.getTotalGpa());
        assertEquals(mockTermGpas.size(), result.getTerms().size());
        assertEquals(mockTermGpas.get(0).getTermId(), result.getTerms().get(0).getTermId());
    }
}
