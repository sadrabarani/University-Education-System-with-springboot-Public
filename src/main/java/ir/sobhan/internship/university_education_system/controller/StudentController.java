package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.StudentNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.exception.UserHasRoleException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateStudentException;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.StudentOutputDto;
import ir.sobhan.internship.university_education_system.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.data.web.PageableDefault;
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
    public ResponseEntity<StudentOutputDto> create(@RequestBody @Valid StudentCreateInputDto dto) throws UserHasRoleException, UserNotFoundByUsernameException, DuplicateStudentException {
        StudentOutputDto created = studentService.createStudent(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/")
    public ResponseEntity<Page<StudentOutputDto>> getAll(@PageableDefault(size = 10) Pageable pageable) {
        Page<StudentOutputDto> page = studentService.getAll(pageable);
        return ResponseEntity.ok(page);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<StudentOutputDto> getById(@PathVariable Long id) throws StudentNotFoundExeption {
        return ResponseEntity.ok(studentService.getById(id));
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
    public ResponseEntity<Void> delete(@PathVariable Long id) throws StudentNotFoundExeption {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

