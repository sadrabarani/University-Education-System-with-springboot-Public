package ir.sobhan.internship.university_education_system.model;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class Staff extends User {

    @Column(nullable = false, unique = true)
    private String personnelId;
}
