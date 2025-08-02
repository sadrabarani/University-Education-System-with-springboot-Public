package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.DtoInput.CourseSectionCreateInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.CourseSectionCreateOutputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.CourseSectionOutputDto;
import ir.sobhan.internship.university_education_system.model.CourseSection;
import ir.sobhan.internship.university_education_system.service.CourseSectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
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

    @PostMapping("/create")
    public CourseSectionCreateOutputDto create(@RequestBody @Valid CourseSectionCreateInputDto section) {
        return sectionService.create(section);
    }

    @GetMapping("/list page")
    public Page<CourseSectionOutputDto> listSections(
            @RequestParam Long termId,
            @RequestParam(required = false) String courseTitle,
            @RequestParam(required = false) String instructorName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return sectionService.listSections(termId, courseTitle, instructorName, page, size);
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


    @GetMapping
    public List<CourseSectionOutputDto> filterSections(
            @RequestParam(required = false) String courseTitle,
            @RequestParam(required = false) String instructorName,
            @RequestParam(required = false) Long termId
    ) {
        return sectionService.filterSections(courseTitle, instructorName, termId);
    }

}
