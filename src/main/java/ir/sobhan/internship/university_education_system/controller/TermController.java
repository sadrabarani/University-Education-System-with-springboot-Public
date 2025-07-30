package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.DtoInput.TermCreateInputDto;
import ir.sobhan.internship.university_education_system.DtoInput.TermNotFoundExeption;
import ir.sobhan.internship.university_education_system.DtoInput.TermUpdateInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.TermOutputDto;
import ir.sobhan.internship.university_education_system.service.TermService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/terms")
@RequiredArgsConstructor
public class TermController {

    private final TermService termService;

    @PostMapping("/create")
    public ResponseEntity<TermOutputDto> create(@RequestBody @Valid TermCreateInputDto dto) {
        TermOutputDto created = termService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/list Terms")
    public ResponseEntity<List<TermOutputDto>> getAll() {
        return ResponseEntity.ok(termService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TermOutputDto> getById(@PathVariable Long id) {
        return termService.getById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new TermNotFoundExeption("Term not found with id: " + id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TermOutputDto> update(@PathVariable Long id,
                                                @RequestBody @Valid TermUpdateInputDto dto) {
        return ResponseEntity.ok(termService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        termService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

