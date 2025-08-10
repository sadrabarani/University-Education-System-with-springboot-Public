package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.CourseNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.CourseSectionNotFoundException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.InstructorNotFoundException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.TermNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.UnauthorizedException;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto.CourseSectionCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto.CourseSectionUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.CourseSectionOutputDto;
import ir.sobhan.internship.university_education_system.service.CourseSectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/course-sections")
public class CourseSectionController {

    private final CourseSectionService sectionService;

    @GetMapping("/term/{termId}")
    public List<CourseSectionOutputDto> getByTerm(@PathVariable Long termId) {
        return sectionService.getSectionsByTerm(termId);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public CourseSectionOutputDto getById(@PathVariable Long id) {
        return sectionService.getById(id);
    }

    @PreAuthorize("hasRole('INSTRUCTOR')")
    @PostMapping("/create")
    public ResponseEntity<CourseSectionOutputDto> create(@RequestBody @Valid CourseSectionCreateInputDto dto) throws TermNotFoundExeption, InstructorNotFoundException, CourseNotFoundExeption {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String instructorUsername = authentication.getName();
        CourseSectionOutputDto created = sectionService.create(dto, instructorUsername);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    @PreAuthorize("isAuthenticated()")
    @GetMapping("/list-page")
    public Page<CourseSectionOutputDto> listSections(
            @RequestParam Long termId,
            @RequestParam(required = false) String courseTitle,
            @RequestParam(required = false) String instructorName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return sectionService.listSections(termId, courseTitle, instructorName, page, size);
    }


    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'INSTRUCTOR')")
    @PutMapping("/{id}")
    public ResponseEntity<CourseSectionOutputDto> update(
            @PathVariable Long id,
            @RequestBody @Valid CourseSectionUpdateInputDto dto
    ) throws InstructorNotFoundException, CourseNotFoundExeption, UnauthorizedException, CourseSectionNotFoundException, TermNotFoundExeption {
        CourseSectionOutputDto updated = sectionService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'INSTRUCTOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws UnauthorizedException, CourseSectionNotFoundException {
        sectionService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<CourseSectionOutputDto> filterSections(
            @RequestParam(required = false) String courseTitle,
            @RequestParam(required = false) String instructorName,
            @RequestParam(required = false) Long termId
    ) {
        return sectionService.filterSections(courseTitle, instructorName, termId);
    }

}
