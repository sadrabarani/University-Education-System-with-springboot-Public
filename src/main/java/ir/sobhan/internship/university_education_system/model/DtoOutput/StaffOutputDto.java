package ir.sobhan.internship.university_education_system.model.DtoOutput;

import lombok.Data;

@Data
public class StaffOutputDto {
    private Long id;
    private String username;
    private String personnelId;
    private boolean active;
}
