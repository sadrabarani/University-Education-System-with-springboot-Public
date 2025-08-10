package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateCourseException;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto.CourseCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto.CourseUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.CourseOutputDto;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.CourseNotFoundExeption;
import ir.sobhan.internship.university_education_system.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PostMapping("/create")
    public ResponseEntity<CourseOutputDto> create(@RequestBody @Valid CourseCreateInputDto dto) throws DuplicateCourseException {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.create(dto));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/")
    public ResponseEntity<Page<CourseOutputDto>> getAll(Pageable pageable) {
        Page<CourseOutputDto> page = courseService.getAll(pageable);
        return ResponseEntity.ok(page);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<CourseOutputDto> getById(@PathVariable Long id) throws CourseNotFoundExeption {
        return courseService.getById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new CourseNotFoundExeption("Course not found with id: " + id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PutMapping("/{id}")
    public ResponseEntity<CourseOutputDto> update(@PathVariable Long id,
                                                  @RequestBody @Valid CourseUpdateInputDto dto) {
        return ResponseEntity.ok(courseService.update(id, dto));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
