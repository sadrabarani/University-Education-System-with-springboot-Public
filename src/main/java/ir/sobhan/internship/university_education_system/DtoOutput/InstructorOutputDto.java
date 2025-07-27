package ir.sobhan.internship.university_education_system.DtoOutput;

import ir.sobhan.internship.university_education_system.model.Instructor;
import lombok.Data;

@Data
public class InstructorOutputDto {
    private Long id;
    private String name;
    private String username;
    private Instructor.Rank rank;
}
