package ir.sobhan.internship.university_education_system.model.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Column(nullable = false, unique = true)
    private String studentId;

    @Enumerated(EnumType.STRING)
    private Degree degree;

    @Temporal(TemporalType.DATE)
    private Date startDate;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseSectionRegistration> registrations;

    @Id
    @GeneratedValue
    private Long id;

    public enum Degree {
        BS, MS, PHD
    }

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", unique = true)
    private User user;
}

