package ir.sobhan.internship.university_education_system.DtoOutput;

import lombok.Data;

@Data
public class StaffOutputDto {
    private Long id;
    private String username;
    private String personnelId;
    private boolean active;
}
