package ir.sobhan.internship.university_education_system.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByIdException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.exception.UserHasRoleException;
import ir.sobhan.internship.university_education_system.model.DtoOutput.StaffOutputDto;
import ir.sobhan.internship.university_education_system.model.entities.Staff;
import ir.sobhan.internship.university_education_system.service.StaffService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/staff")
@AllArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "bearerAuth")
public class StaffController {

    private final StaffService staffService;


    @PostMapping("/activate")
    public ResponseEntity<StaffOutputDto> activateStaff(@RequestParam String username,
                                                        @RequestParam String personnelNumber) throws UserHasRoleException, UserNotFoundByUsernameException {
        Staff staff = staffService.createStaff(username, personnelNumber);
        return ResponseEntity.ok(StaffOutputDto.of(staff));
    }

    @GetMapping("/")
    public List<StaffOutputDto> listAll() {
        return staffService.listAllStaff()
                .stream()
                .map(StaffOutputDto::of)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffOutputDto> getById(@PathVariable Long id) throws UserNotFoundByIdException {
        Staff staff = staffService.getByIdStaff(id);
        return ResponseEntity.ok(StaffOutputDto.of(staff));
    }


    @PutMapping("/{id}")
    public ResponseEntity<StaffOutputDto> update(@PathVariable Long id,
                                                 @RequestParam String newPersonnelNumber) {
        Staff updated = staffService.updateStaff(id, newPersonnelNumber);
        return ResponseEntity.ok(StaffOutputDto.of(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws UserNotFoundByIdException {
        staffService.deleteStaff(id);
        return ResponseEntity.noContent().build();
    }
}

