package ir.sobhan.internship.university_education_system.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;


import java.util.Date;
import java.util.List;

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

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseSectionRegistration> registrations;


    public enum Degree {
        BS, MS, PHD
    }
}

