package ir.sobhan.internship.university_education_system.model.DtoOutput;

import ir.sobhan.internship.university_education_system.model.entities.Instructor;
import lombok.Data;

@Data
public class InstructorOutputDto {
    private Long id;
    private String name;
    private String username;
    private Instructor.Rank rank;
}
