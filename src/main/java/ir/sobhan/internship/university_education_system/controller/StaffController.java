package ir.sobhan.internship.university_education_system.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.sobhan.internship.university_education_system.model.DtoOutput.StaffOutputDto;
import ir.sobhan.internship.university_education_system.model.entities.Staff;
import ir.sobhan.internship.university_education_system.service.StaffService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/staff")
@AllArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "bearerAuth")
public class StaffController {

    private final StaffService staffService;


    @PostMapping("/activate")
    public ResponseEntity<StaffOutputDto> activateStaff(@RequestParam String username,
                                                        @RequestParam String personnelNumber) {
        Staff staff = staffService.createStaff(username, personnelNumber);
        return ResponseEntity.ok(toDto(staff));
    }

    @GetMapping("/list")
    public List<StaffOutputDto> listAll() {
        return staffService.listAllStaff()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffOutputDto> getById(@PathVariable Long id) {
        return staffService.getByIdStaff(id)
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StaffOutputDto> update(@PathVariable Long id,
                                                 @RequestParam String newPersonnelNumber) {
        Staff updated = staffService.updateStaff(id, newPersonnelNumber);
        return ResponseEntity.ok(toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = staffService.deleteStaff(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }


    private StaffOutputDto toDto(Staff staff) {
        StaffOutputDto dto = new StaffOutputDto();
        dto.setId(staff.getId());
        dto.setUsername(staff.getUser().getUsername());
        dto.setPersonnelId(staff.getPersonnelId());
        dto.setActive(staff.getUser().isActive());
        return dto;
    }
}

