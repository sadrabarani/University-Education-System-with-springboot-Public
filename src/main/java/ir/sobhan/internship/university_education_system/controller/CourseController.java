package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.DtoInput.CourseCreateInputDto;
import ir.sobhan.internship.university_education_system.DtoInput.CourseUpdateInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.CourseOutputDto;
import ir.sobhan.internship.university_education_system.exception.CourseNotFoundExeption;
import ir.sobhan.internship.university_education_system.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping("/create")
    public ResponseEntity<CourseOutputDto> create(@RequestBody @Valid CourseCreateInputDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.create(dto));
    }

    @GetMapping("/list all")
    public ResponseEntity<List<CourseOutputDto>> getAll() {
        return ResponseEntity.ok(courseService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseOutputDto> getById(@PathVariable Long id) {
        return courseService.getById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new CourseNotFoundExeption("Course not found with id: " + id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseOutputDto> update(@PathVariable Long id,
                                                  @RequestBody @Valid CourseUpdateInputDto dto) {
        return ResponseEntity.ok(courseService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
