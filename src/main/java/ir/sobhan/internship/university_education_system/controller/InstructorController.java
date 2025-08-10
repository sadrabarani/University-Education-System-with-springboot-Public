package ir.sobhan.internship.university_education_system.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByIdException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.exception.UserHasRoleException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateInstructorException;
import ir.sobhan.internship.university_education_system.model.DtoInput.InstructorInputDto.InstructorCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.InstructorInputDto.InstructorUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.InstructorOutputDto;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.InstructorNotFoundException;
import ir.sobhan.internship.university_education_system.service.InstructorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructor")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class InstructorController {

    private final InstructorService instructorService;

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PostMapping("/activate")
    public ResponseEntity<InstructorOutputDto> createInstructor(@RequestBody @Valid InstructorCreateInputDto dto) throws UserHasRoleException, DuplicateInstructorException, UserNotFoundByUsernameException {
        InstructorOutputDto created = instructorService.createInstructor(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/Instructor-list")
    public ResponseEntity<List<InstructorOutputDto>> getAll() {
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<InstructorOutputDto> getById(@PathVariable Long id) throws InstructorNotFoundException {
        return ResponseEntity.ok(instructorService.getInstructorById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PutMapping("update/{id}")
    public ResponseEntity<InstructorOutputDto> updateInstructor(
            @PathVariable Long id,
            @RequestBody @Valid InstructorUpdateInputDto dto
    ) throws InstructorNotFoundException {
        InstructorOutputDto updated = instructorService.updateInstructor(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) throws UserNotFoundByIdException {
        instructorService.deleteInstructor(id);
        return ResponseEntity.noContent().build();
    }
}