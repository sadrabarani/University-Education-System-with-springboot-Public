package ir.sobhan.internship.university_education_system.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity

@Table(name = "users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "username"),
                @UniqueConstraint(columnNames = "phone"),
                @UniqueConstraint(columnNames = "nationalId")
        })
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String phone;

    @Column(unique = true, nullable = false)
    private String nationalId;

    private boolean admin = false;
    private boolean active = false;
}