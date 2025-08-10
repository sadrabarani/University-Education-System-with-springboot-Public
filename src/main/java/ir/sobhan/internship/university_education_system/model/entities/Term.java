package ir.sobhan.internship.university_education_system.model.entities;

import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermOutputDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Term {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String title;
    private Date startDate;
    private Date endDate;
    private boolean open = false;

    @OneToMany(mappedBy = "term", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseSection> courseSections;


    public static TermOutputDto of(Term term) {
        TermOutputDto dto = new TermOutputDto();
        dto.setId(term.getId());
        dto.setTitle(term.getTitle());
        dto.setStartDate(term.getStartDate());
        dto.setEndDate(term.getEndDate());
        dto.setOpen(term.isOpen());
        return dto;
    }
}