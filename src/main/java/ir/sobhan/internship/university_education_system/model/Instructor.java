package ir.sobhan.internship.university_education_system.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Instructor extends User {

    @Enumerated(EnumType.STRING)
    private Rank rank;

    public enum Rank {
        ASSISTANT, ASSOCIATE, FULL
    }
}
