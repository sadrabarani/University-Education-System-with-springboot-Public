package ir.sobhan.internship.university_education_system.controller;


import ir.sobhan.internship.university_education_system.DtoInput.CourseSectionRegisterInputDto;
import ir.sobhan.internship.university_education_system.DtoInput.GradeBulkInputDto;
import ir.sobhan.internship.university_education_system.DtoInput.RegisteredStudentOutputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.TermGradeOutDto;
import ir.sobhan.internship.university_education_system.DtoOutput.TranscriptSummaryDto;
import ir.sobhan.internship.university_education_system.service.CourseSectionRegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/course-sections")
public class CourseSectionRegistrationController {

    private final CourseSectionRegistrationService registrationService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid CourseSectionRegisterInputDto dto) {
        registrationService.registerStudent(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{sectionId}/students")
    public List<RegisteredStudentOutputDto> listRegisteredStudents(@PathVariable Long sectionId) {
        return registrationService.getRegisteredStudents(sectionId);
    }

    @PostMapping("/set grade/")
    public ResponseEntity<Void> gradeStudentsBulk(@RequestBody @Valid GradeBulkInputDto dto) {
        registrationService.gradeStudentsBulk(dto);
        return ResponseEntity.ok().build();
    }


    @GetMapping("student/{studentId}/term-report")
    public ResponseEntity<TermGradeOutDto> getTermReport(
            @PathVariable Long studentId,
            @RequestParam Long termId) {
        return ResponseEntity.ok(registrationService.getStudentTermGrades(studentId, termId));
    }

    @GetMapping("/{studentId}/transcript-summary")
    public ResponseEntity<TranscriptSummaryDto> getTranscriptSummary(@PathVariable Long studentId) {
        return ResponseEntity.ok(registrationService.getTranscriptSummary(studentId));
    }

}

