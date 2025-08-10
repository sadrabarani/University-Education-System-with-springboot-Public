package ir.sobhan.internship.university_education_system.model.DtoOutput;

import ir.sobhan.internship.university_education_system.model.entities.Staff;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StaffOutputDto {
    private final Long id;
    private final String username;
    private final String personnelId;
    private final boolean active;

    public static StaffOutputDto of(Staff staff) {
        return StaffOutputDto.builder()
                .id(staff.getId())
                .username(staff.getUser().getUsername())
                .personnelId(staff.getPersonnelId())
                .active(staff.getUser().isActive())
                .build();
    }
}
