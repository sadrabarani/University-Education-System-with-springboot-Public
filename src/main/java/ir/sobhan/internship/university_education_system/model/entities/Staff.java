package ir.sobhan.internship.university_education_system.model.entities;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @Column(nullable = false, unique = true)
    private String personnelId;
}
