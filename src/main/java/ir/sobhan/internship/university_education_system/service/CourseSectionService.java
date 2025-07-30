package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.*;
import ir.sobhan.internship.university_education_system.DtoInput.CourseSectionCreateInputDto;
import ir.sobhan.internship.university_education_system.DtoInput.CourseSectionUpdateInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.CourseSectionOutputDto;
import ir.sobhan.internship.university_education_system.model.Course;
import ir.sobhan.internship.university_education_system.model.CourseSection;
import ir.sobhan.internship.university_education_system.model.Instructor;
import ir.sobhan.internship.university_education_system.model.Term;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseSectionService {

    private final CourseSectionRepository sectionRepository;
    private final CourseSectionRegistrationRepository registrationRepository;

    public List<CourseSectionOutputDto> getSectionsByTerm(Long termId) {
        List<CourseSection> sections = sectionRepository.findByTermId(termId);
        return sections.stream()
                .map(section -> new CourseSectionOutputDto(
                        section.getId(),
                        section.getCourse().getTitle(),
                        section.getInstructor().getUser().getName(),
                        section.getTerm().getTitle(),
                        registrationRepository.countStudentsByCourseSectionId(section.getId())
                ))
                .toList();
    }

    public CourseSectionOutputDto getById(Long id) {
        CourseSection section = sectionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Section not found"));

        return new CourseSectionOutputDto(
                section.getId(),
                section.getCourse().getTitle(),
                section.getInstructor().getUser().getName(),
                section.getTerm().getTitle(),
                registrationRepository.countStudentsByCourseSectionId(id)
        );
    }

    public CourseSection create(CourseSection section) {
        return sectionRepository.save(section);
    }

    public CourseSection update(Long id, CourseSection updated) {
        CourseSection existing = sectionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Section not found"));

        existing.setCourse(updated.getCourse());
        existing.setInstructor(updated.getInstructor());
        existing.setTerm(updated.getTerm());

        return sectionRepository.save(existing);
    }

    public void delete(Long id) {
        CourseSection section = sectionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Section not found"));

        if (!section.getRegistrations().isEmpty()) {
            throw new RuntimeException("Cannot delete section with registered students");
        }

        sectionRepository.delete(section);
    }
}

