package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.*;
import ir.sobhan.internship.university_education_system.DtoInput.CourseSectionCreateInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.CourseSectionCreateOutputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.CourseSectionOutputDto;
import ir.sobhan.internship.university_education_system.model.Course;
import ir.sobhan.internship.university_education_system.model.CourseSection;
import ir.sobhan.internship.university_education_system.model.Instructor;
import ir.sobhan.internship.university_education_system.model.Term;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseSectionService {

    private final TermRepository termRepository;
    private final InstructorRepository instructorRepository;
    private final CourseRepository courseRepository;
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
                        section.getTerm().getStartDate(),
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
                section.getTerm().getStartDate(),
                registrationRepository.countStudentsByCourseSectionId(id)
        );
    }

    public CourseSectionCreateOutputDto create(CourseSectionCreateInputDto courseSectionCreateInputDto) {
        Term term = termRepository.findById(courseSectionCreateInputDto.getTermId())
                .orElseThrow(() -> new RuntimeException("Term not found"));

        Course course = courseRepository.findById(courseSectionCreateInputDto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Instructor instructor = instructorRepository.findById(courseSectionCreateInputDto.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        CourseSection section = new CourseSection();
        section.setCourse(course);
        section.setTerm(term);
        section.setInstructor(instructor);
        sectionRepository.save(section);
        return new CourseSectionCreateOutputDto(
                section.getId(),
                course.getTitle(),
                instructor.getUser().getName() + " " + instructor.getRank(),
                term.getTitle(),
                term.getStartDate()
        );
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

    public List<CourseSectionOutputDto> filterSections(String courseTitle, String instructorName, Long termId) {
        List<CourseSection> sections = sectionRepository.findByFilters(courseTitle, instructorName, termId);
        return sections.stream()
                .map(section -> new CourseSectionOutputDto(
                        section.getId(),
                        section.getCourse().getTitle(),
                        section.getInstructor().getUser().getName(),
                        section.getTerm().getTitle(),
                        section.getTerm().getStartDate(),
                        registrationRepository.countStudentsByCourseSectionId(section.getId())
                ))
                .toList();
    }

    public Page<CourseSectionOutputDto> listSections(Long termId, String courseTitle, String instructorName, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        return sectionRepository
                .findByTermIdAndFilters(termId, courseTitle, instructorName, pageable)
                .map(section -> new CourseSectionOutputDto(
                        section.getId(),
                        section.getCourse().getTitle(),
                        section.getInstructor().getUser().getName(),
                        section.getTerm().getTitle(),
                        section.getTerm().getStartDate(),
                        registrationRepository.countStudentsByCourseSectionId(section.getId())
                ));
    }
}

