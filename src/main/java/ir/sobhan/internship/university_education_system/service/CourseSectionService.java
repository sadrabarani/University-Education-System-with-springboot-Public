package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.*;
import ir.sobhan.internship.university_education_system.exception.*;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.CourseNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.CourseSectionNotFoundException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.InstructorNotFoundException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.TermNotFoundExeption;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto.CourseSectionCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto.CourseSectionUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.CourseSectionOutputDto;
import ir.sobhan.internship.university_education_system.model.entities.Course;
import ir.sobhan.internship.university_education_system.model.entities.CourseSection;
import ir.sobhan.internship.university_education_system.model.entities.Instructor;
import ir.sobhan.internship.university_education_system.model.entities.Term;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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

    public CourseSectionOutputDto create(CourseSectionCreateInputDto dto, String instructorUsername) {
        Term term = termRepository.findById(dto.getTermId())
                .orElseThrow(() -> new TermNotFoundExeption("Term not found with id: " + dto.getTermId()));

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new CourseNotFoundExeption("Course not found with id: " + dto.getCourseId()));

        Instructor instructor = instructorRepository.findByUserUsername(instructorUsername)
                .orElseThrow(() -> new InstructorNotFoundException("Instructor not found for username: " + instructorUsername));

        CourseSection section = new CourseSection();
        section.setCourse(course);
        section.setTerm(term);
        section.setInstructor(instructor);
        CourseSection savedSection = sectionRepository.save(section);

        return mapToDto(savedSection);
    }

    public List<CourseSectionOutputDto> getAll() {
        return sectionRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }


    public CourseSectionOutputDto update(Long id, CourseSectionUpdateInputDto dto) {
        CourseSection existing = sectionRepository.findById(id)
                .orElseThrow(() -> new CourseSectionNotFoundException("Section not found with id: " + id));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean isAuthorized = isInstructorOfSection(existing, authentication) || hasAdminOrStaffRole(authentication);
        if (!isAuthorized) {
            throw new UnauthorizedException("You are not authorized to update this course section.");
        }

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new CourseNotFoundExeption("Course not found with id: " + dto.getCourseId()));
        Term term = termRepository.findById(dto.getTermId())
                .orElseThrow(() -> new TermNotFoundExeption("Term not found with id: " + dto.getTermId()));
        Instructor instructor = instructorRepository.findById(dto.getInstructorId())
                .orElseThrow(() -> new InstructorNotFoundException("Instructor not found with id: " + dto.getInstructorId()));

        existing.setCourse(course);
        existing.setTerm(term);
        existing.setInstructor(instructor);

        CourseSection updatedSection = sectionRepository.save(existing);
        return mapToDto(updatedSection);
    }

    public void delete(Long id) {
        CourseSection section = sectionRepository.findById(id)
                .orElseThrow(() -> new CourseSectionNotFoundException("Section not found with id: " + id));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean isAuthorized = isInstructorOfSection(section, authentication) || hasAdminOrStaffRole(authentication);
        if (!isAuthorized) {
            throw new UnauthorizedException("You are not authorized to delete this course section.");
        }

        if (!section.getRegistrations().isEmpty()) {
            throw new RuntimeException("Cannot delete section with registered students");
        }
        sectionRepository.delete(section);
    }

    private CourseSectionOutputDto mapToDto(CourseSection section) {
        CourseSectionOutputDto courseSectionOutputDto = new CourseSectionOutputDto();
        courseSectionOutputDto.setId(section.getId());
        courseSectionOutputDto.setCourseTitle(section.getCourse().getTitle());
        courseSectionOutputDto.setTermTitle(section.getTerm().getTitle());
        courseSectionOutputDto.setStartDate(section.getTerm().getStartDate());
        courseSectionOutputDto.setStudentCount(section.getRegistrations() != null ? section.getRegistrations().size() : 0);
        courseSectionOutputDto.setInstructorName(section.getInstructor().getUser().getName());
        return courseSectionOutputDto;
    }

    private boolean isInstructorOfSection(CourseSection section, Authentication authentication) {
        return section.getInstructor().getUser().getUsername().equals(authentication.getName());
    }

    private boolean hasAdminOrStaffRole(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ROLE_STAFF"));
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

