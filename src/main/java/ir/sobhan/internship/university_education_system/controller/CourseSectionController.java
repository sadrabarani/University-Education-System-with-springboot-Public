package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.DtoOutput.CourseSectionOutputDto;
import ir.sobhan.internship.university_education_system.model.CourseSection;
import ir.sobhan.internship.university_education_system.service.CourseSectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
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

    @GetMapping("/{id}")
    public CourseSectionOutputDto getById(@PathVariable Long id) {
        return sectionService.getById(id);
    }

    @PostMapping
    public CourseSection create(@RequestBody @Valid CourseSection section) {
        return sectionService.create(section);
    }

    @PutMapping("/{id}")
    public CourseSection update(@PathVariable Long id, @RequestBody @Valid CourseSection section) {
        return sectionService.update(id, section);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        sectionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
