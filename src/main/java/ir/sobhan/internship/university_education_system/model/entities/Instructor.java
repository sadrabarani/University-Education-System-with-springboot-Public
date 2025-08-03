package ir.sobhan.internship.university_education_system.model.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Instructor  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @Enumerated(EnumType.STRING)
    private Rank rank;

    public enum Rank {
        ASSISTANT, ASSOCIATE, FULL
    }
}
