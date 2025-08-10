package ir.sobhan.internship.university_education_system.integration;

import ir.sobhan.internship.university_education_system.Dao.CourseSectionRegistrationRepository;
import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.StudentNotFoundExeption;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGpaDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TranscriptSummaryDto;
import ir.sobhan.internship.university_education_system.model.entities.Student;
import ir.sobhan.internship.university_education_system.model.entities.User;
import ir.sobhan.internship.university_education_system.service.CourseSectionRegistrationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
class StudentReportServiceTest {

    @Autowired
    private CourseSectionRegistrationService registrationService;

    @MockBean
    private StudentRepository studentRepository;

    @MockBean
    private CourseSectionRegistrationRepository registrationRepository;

    @Test
    void testGetTranscriptSummary() throws StudentNotFoundExeption {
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

        when(studentRepository.findByUserUsername(studentUsername)).thenReturn(Optional.of(mockStudent));
        when(registrationRepository.calculateOverallGPA(mockStudent)).thenReturn(mockOverallGpa);
        when(registrationRepository.calculateAllTermGPAs(mockStudent)).thenReturn(mockTermGpas);

        TranscriptSummaryDto result = registrationService.getTranscriptSummary(studentUsername);

        assertEquals(mockOverallGpa, result.getTotalGpa());
        assertEquals(mockTermGpas.size(), result.getTerms().size());
        assertEquals(mockTermGpas.get(0).getTermId(), result.getTerms().get(0).getTermId());
    }
}

