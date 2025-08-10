package ir.sobhan.internship.university_education_system.model.DtoOutput;

import ir.sobhan.internship.university_education_system.model.entities.Student;
import lombok.*;

import java.util.Date;


@Getter@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentOutputDto {
    private Long id;
    private String studentId;
    private Student.Degree degree;
    private Date startDate;
    private String username;
    private String name;
}
