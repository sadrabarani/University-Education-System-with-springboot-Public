package ir.sobhan.internship.university_education_system.Dto;
import lombok.Data;

import java.util.Date;

@Data
public class StudentDto extends UserDto {
    private String studentId;
    private String degree;
    private Date startDate;
}

