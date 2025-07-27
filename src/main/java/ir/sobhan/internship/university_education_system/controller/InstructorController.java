package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.DtoInput.InstructorCreateInputDto;
import ir.sobhan.internship.university_education_system.DtoInput.InstructorUpdateInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.InstructorOutputDto;
import ir.sobhan.internship.university_education_system.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @PostMapping
    public ResponseEntity<String> createInstructor(@RequestBody InstructorCreateInputDto dto) {
        instructorService.createInstructor(dto);
        return ResponseEntity.ok("Instructor created");
    }

    @GetMapping
    public ResponseEntity<List<InstructorOutputDto>> getAll() {
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstructorOutputDto> getById(@PathVariable Long id) {
        return instructorService.getInstructorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateInstructor(
            @PathVariable Long id,
            @RequestBody InstructorUpdateInputDto dto
    ) {
        try {
            instructorService.updateInstructor(id, dto);
            return ResponseEntity.ok("Instructor updated");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInstructor(@PathVariable Long id) {
        boolean deleted = instructorService.deleteInstructor(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Instructor deleted");
    }

}

