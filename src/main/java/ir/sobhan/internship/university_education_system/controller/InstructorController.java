package ir.sobhan.internship.university_education_system.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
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
    public ResponseEntity<InstructorOutputDto> createInstructor(@RequestBody @Valid InstructorCreateInputDto dto) {
        InstructorOutputDto created = instructorService.createInstructor(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/Instructor list")
    public ResponseEntity<List<InstructorOutputDto>> getAll() {
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<InstructorOutputDto> getById(@PathVariable Long id) {
        return instructorService.getInstructorById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new InstructorNotFoundException("Instructor not found with id: " + id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @PutMapping("update/{id}")
    public ResponseEntity<InstructorOutputDto> updateInstructor(
            @PathVariable Long id,
            @RequestBody @Valid InstructorUpdateInputDto dto
    ) {
        InstructorOutputDto updated = instructorService.updateInstructor(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        boolean deleted = instructorService.deleteInstructor(id);
        if (!deleted) {
            throw new InstructorNotFoundException("Instructor not found with id: " + id);
        }
        return ResponseEntity.noContent().build();
    }
}

