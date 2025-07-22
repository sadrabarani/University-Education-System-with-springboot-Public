package ir.sobhan.internship.university_education_system.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


import java.util.Date;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Student extends User {

    @Column(nullable = false, unique = true)
    private String studentId;

    @Enumerated(EnumType.STRING)
    private Degree degree;

    @Temporal(TemporalType.DATE)
    private Date startDate;

    public enum Degree {
        BS, MS, PHD
    }
}

