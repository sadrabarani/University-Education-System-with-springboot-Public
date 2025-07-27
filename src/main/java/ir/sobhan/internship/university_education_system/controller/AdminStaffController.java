package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.model.Staff;
import ir.sobhan.internship.university_education_system.service.StaffService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/staff")
@AllArgsConstructor
//@PreAuthorize("hasAuthority('ADMIN')")
public class AdminStaffController {

    private final StaffService staffService;

    @PostMapping("/activate")
    public ResponseEntity<Staff> activateStaff(@RequestParam String username,
                                               @RequestParam String personnelNumber) {
        Staff staff = staffService.createStaff(username, personnelNumber);
        return ResponseEntity.ok(staff);
    }

    @GetMapping("/List Staff")
    public List<Staff> listAll() {
        return staffService.listAllStaff();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Staff> getById(@PathVariable Long id) {
        return staffService.getByIdStaff(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Staff> update(@PathVariable Long id,
                                        @RequestParam String newPersonnelNumber) {
        return ResponseEntity.ok(staffService.updateStaff(id, newPersonnelNumber));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = staffService.deleteStaff(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}

