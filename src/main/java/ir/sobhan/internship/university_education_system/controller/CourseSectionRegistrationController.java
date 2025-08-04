package ir.sobhan.internship.university_education_system.controller;


import ir.sobhan.internship.university_education_system.model.DtoInput.GradeBulkInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto.CourseSectionRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.RegisteredStudentOutputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGradeOutDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TranscriptSummaryDto;
import ir.sobhan.internship.university_education_system.service.CourseSectionRegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/course-sections")
public class CourseSectionRegistrationController {

    private final CourseSectionRegistrationService registrationService;

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid CourseSectionRegisterInputDto dto) {
        registrationService.registerStudent(dto);
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasAnyRole('STAFF','ADMIN','INSTRUCTOR')")
    @GetMapping("/{sectionId}/students")
    public List<RegisteredStudentOutputDto> listRegisteredStudents(@PathVariable Long sectionId) {
        return registrationService.getRegisteredStudents(sectionId);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/set grade/")
    public ResponseEntity<Void> gradeStudentsBulk(@RequestBody @Valid GradeBulkInputDto dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String instructorUsername = authentication.getName();
        registrationService.gradeStudentsBulk(dto, instructorUsername);
        return ResponseEntity.ok().build();
    }


    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("student/term-report")
    public ResponseEntity<TermGradeOutDto> getTermReport(
            @RequestParam Long termId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String studentUsername = authentication.getName();
        return ResponseEntity.ok(registrationService.getStudentTermGrades(studentUsername, termId));
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/student/transcript-summary")
    public ResponseEntity<TranscriptSummaryDto> getTranscriptSummary() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String studentUsername = authentication.getName();
        return ResponseEntity.ok(registrationService.getTranscriptSummary(studentUsername));
    }
}

