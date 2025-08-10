package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.CourseSectionRegistrationRepository;
import ir.sobhan.internship.university_education_system.Dao.CourseSectionRepository;
import ir.sobhan.internship.university_education_system.Dao.InstructorRepository;
import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.CourseNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.CourseSectionNotFoundException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.InstructorNotFoundException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.StudentNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.StudentNotSignInExcpetion;
import ir.sobhan.internship.university_education_system.exception.UnauthorizedException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateStudentException;
import ir.sobhan.internship.university_education_system.model.DtoInput.GradeBulkInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto.CourseGradeInfoDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto.CourseSectionRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentGradeDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.RegisteredStudentOutputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGpaDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGradeOutDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TranscriptSummaryDto;
import ir.sobhan.internship.university_education_system.model.entities.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CourseSectionRegistrationService {
    private final CourseSectionRegistrationRepository registrationRepository;
    private final StudentRepository studentRepository;
    private final CourseSectionRepository courseSectionRepository;
    private final InstructorRepository instructorRepository;

    public void registerStudent(CourseSectionRegisterInputDto dto) throws DuplicateStudentException {
        CourseSection courseSection = courseSectionRepository.getById(dto.getCourseSectionId());
        Student student = studentRepository.getById(dto.getStudentId());

        boolean exists = registrationRepository.existsByCourseSectionAndStudent(courseSection, student);
        if (exists) {
            throw new DuplicateStudentException("student already assign");
        }

        CourseSectionRegistration registration = CourseSectionRegistration.builder()
                .courseSection(courseSection)
                .student(student)
                .build();

        registrationRepository.save(registration);
    }

    public List<RegisteredStudentOutputDto> getRegisteredStudents(Long courseSectionId) throws UnauthorizedException, CourseNotFoundExeption {
        CourseSection section = courseSectionRepository.findById(courseSectionId)
                .orElseThrow(() -> new CourseNotFoundExeption("Course section not found"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean isAuthorized = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ROLE_STAFF"));

        if (!isAuthorized && !section.getInstructor().getUser().getUsername().equals(authentication.getName())) {
            throw new UnauthorizedException("You are not authorized to view this list.");
        }

        List<CourseSectionRegistration> registrations = registrationRepository.findByCourseSectionId(courseSectionId);

        return registrations.stream().map(reg -> {
            Student s = reg.getStudent();
            return RegisteredStudentOutputDto.builder()
                    .studentId(s.getId())
                    .name(s.getUser().getName())
                    .studentNumber(s.getStudentId())
                    .score(reg.getScore())
                    .build();
        }).toList();
    }

    public void gradeStudentsBulk(GradeBulkInputDto dto, String instructorUsername) throws UnauthorizedException, InstructorNotFoundException, CourseSectionNotFoundException, StudentNotSignInExcpetion {
        Instructor instructor = instructorRepository.findByUserUsername(instructorUsername)
                .orElseThrow(() -> new InstructorNotFoundException("Instructor not found"));

        CourseSection courseSection = courseSectionRepository.findById(dto.getCourseSectionId())
                .orElseThrow(() -> new CourseSectionNotFoundException("Course section not found"));

        if (!courseSection.getInstructor().equals(instructor)) {
            throw new UnauthorizedException("You are not the instructor for this course section.");
        }

        List<Long> studentIds = dto.getStudentGrades()
                .stream()
                .map(StudentGradeDto::getStudentId)
                .toList();

        List<CourseSectionRegistration> registrations = registrationRepository
                .findByCourseSectionIdAndStudentIdIn(dto.getCourseSectionId(), studentIds);

        if (registrations.size() != studentIds.size()) {
            throw new StudentNotSignInExcpetion("some student not sign in ");
        }

        Map<Long, Double> studentGradeMap = dto.getStudentGrades().stream()
                .collect(Collectors.toMap(StudentGradeDto::getStudentId, StudentGradeDto::getGrade));

        registrations.forEach(reg -> {
            reg.setScore(studentGradeMap.get(reg.getStudent().getId()));
        });

        registrationRepository.saveAll(registrations);
    }


    public TermGradeOutDto getStudentTermGrades(String studentUsername, Long termId) throws StudentNotFoundExeption {
        Student student = studentRepository.findByUserUsername(studentUsername)
                .orElseThrow(() -> new StudentNotFoundExeption("Student not found for username: " + studentUsername));

        List<CourseSectionRegistration> registrations =
                registrationRepository.findByStudentIdAndCourseSection_Term_Id(student.getId(), termId);

        List<CourseGradeInfoDto> courseInfos = buildCourseInfoList(registrations);
        double gpa = calculateTermGPA(registrations);

        return TermGradeOutDto.builder()
                .gpa(gpa)
                .courses(courseInfos)
                .build();
    }

    private double calculateTermGPA(List<CourseSectionRegistration> registrations) {
        OptionalDouble optionalGpa = registrations.stream()
                .filter(reg -> reg.getScore() != null)
                .collect(Collectors.teeing(
                        Collectors.summingDouble(reg -> reg.getScore() * reg.getCourseSection().getCourse().getUnits()),
                        Collectors.summingInt(reg -> reg.getCourseSection().getCourse().getUnits()),
                        (totalWeightedGrade, totalUnits) -> {
                            if (totalUnits > 0) {
                                return OptionalDouble.of(totalWeightedGrade / totalUnits);
                            }
                            return OptionalDouble.empty();
                        }
                ));

        return optionalGpa.orElse(0.0);
    }

    private List<CourseGradeInfoDto> buildCourseInfoList(List<CourseSectionRegistration> registrations) {
        List<CourseGradeInfoDto> courseInfos = registrations.stream()
                .map(reg -> {
                    CourseSection section = reg.getCourseSection();
                    Course course = section.getCourse();
                    return new CourseGradeInfoDto(
                            section.getId(),
                            course.getTitle(),
                            course.getUnits(),
                            section.getInstructor().getUser().getName(),
                            reg.getScore()
                    );
                })
                .toList();

        return courseInfos;
    }

    public TranscriptSummaryDto getTranscriptSummary(String studentUsername) throws StudentNotFoundExeption {
        Student student = studentRepository.findByUserUsername(studentUsername)
                .orElseThrow(() -> new StudentNotFoundExeption("Student not found for username: " + studentUsername));

        Double overallGpa = registrationRepository.calculateOverallGPA(student);
        List<TermGpaDto> termGpas = registrationRepository.calculateAllTermGPAs(student);

        return TranscriptSummaryDto.builder()
                .totalGpa(overallGpa)
                .terms(termGpas)
                .build();
    }
}
