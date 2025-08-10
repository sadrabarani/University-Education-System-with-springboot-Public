package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateTermException;
import ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto.TermCreateInputDto;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.TermNotFoundExeption;
import ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto.TermUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermOutputDto;
import ir.sobhan.internship.university_education_system.service.TermService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/terms")
@RequiredArgsConstructor
public class TermController {

    private final TermService termService;

    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @PostMapping("/create")
    public ResponseEntity<TermOutputDto> create(@RequestBody @Valid TermCreateInputDto dto) throws DuplicateTermException {
        TermOutputDto created = termService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/list-Terms")
    public ResponseEntity<List<TermOutputDto>> getAll() {
        return ResponseEntity.ok(termService.getAll());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<TermOutputDto> getById(@PathVariable Long id) throws TermNotFoundExeption {
        return termService.getById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new TermNotFoundExeption("Term not found with id: " + id));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @PutMapping("/{id}")
    public ResponseEntity<TermOutputDto> update(@PathVariable Long id,
                                                @RequestBody @Valid TermUpdateInputDto dto) throws TermNotFoundExeption {
        return ResponseEntity.ok(termService.update(id, dto));
    }

    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws TermNotFoundExeption {
        termService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

