package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.StudentOutputDto;
import ir.sobhan.internship.university_education_system.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PostMapping("/register")
    public ResponseEntity<StudentOutputDto> create(@RequestBody @Valid StudentCreateInputDto dto) {
        StudentOutputDto created = studentService.createStudent(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/list all")
    public ResponseEntity<List<StudentOutputDto>> getAll() {
        return ResponseEntity.ok(studentService.getAll());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<StudentOutputDto> getById(@PathVariable Long id) {
        return studentService.getById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PutMapping("/{id}")
    public ResponseEntity<StudentOutputDto> update(@PathVariable Long id,
                                                   @RequestBody @Valid StudentUpdateInputDto dto) {
        StudentOutputDto updated = studentService.updateStudent(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

