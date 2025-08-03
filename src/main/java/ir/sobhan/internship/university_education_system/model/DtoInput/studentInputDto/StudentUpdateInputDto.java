package ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto;

import ir.sobhan.internship.university_education_system.model.entities.Student;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class StudentUpdateInputDto {
    private Long id;
    private Date startDate;
    private Student.Degree degree;
}
