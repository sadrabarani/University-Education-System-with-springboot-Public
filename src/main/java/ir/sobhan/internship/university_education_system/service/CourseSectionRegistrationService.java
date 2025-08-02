package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.CourseRepository;
import ir.sobhan.internship.university_education_system.Dao.CourseSectionRegistrationRepository;
import ir.sobhan.internship.university_education_system.Dao.CourseSectionRepository;
import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.DtoInput.*;
import ir.sobhan.internship.university_education_system.DtoOutput.TermGpaDto;
import ir.sobhan.internship.university_education_system.DtoOutput.TermGradeOutDto;
import ir.sobhan.internship.university_education_system.DtoOutput.TranscriptSummaryDto;
import ir.sobhan.internship.university_education_system.model.Course;
import ir.sobhan.internship.university_education_system.model.CourseSection;
import ir.sobhan.internship.university_education_system.model.CourseSectionRegistration;
import ir.sobhan.internship.university_education_system.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CourseSectionRegistrationService {
    private final CourseRepository courseRepository;
    private final CourseSectionRegistrationRepository registrationRepository;
    private final StudentRepository studentRepository;
    private final CourseSectionRepository courseSectionRepository;

    public void registerStudent(CourseSectionRegisterInputDto dto) {
        CourseSection courseSection = courseSectionRepository.getById(dto.getCourseSectionId());
        Student student = studentRepository.getById(dto.getStudentId());

        boolean exists = registrationRepository.existsByCourseSectionAndStudent(courseSection, student);
        if (exists) {
            throw new IllegalStateException("student already assign");
        }

        CourseSectionRegistration registration = new CourseSectionRegistration();
        registration.setCourseSection(courseSection);
        registration.setStudent(student);

        registrationRepository.save(registration);
    }

    public List<RegisteredStudentOutputDto> getRegisteredStudents(Long courseSectionId) {
        List<CourseSectionRegistration> registrations = registrationRepository.findByCourseSectionId(courseSectionId);

        return registrations.stream().map(reg -> {
            Student s = reg.getStudent();
            return new RegisteredStudentOutputDto(
                    s.getId(),
                    s.getUser().getName(),
                    s.getStudentId(),
                    reg.getScore()
            );
        }).toList();
    }

    public void gradeStudentsBulk(GradeBulkInputDto dto) {
        List<Long> studentIds = dto.getStudentGrades()
                .stream()
                .map(StudentGradeDto::getStudentId)
                .toList();

        List<CourseSectionRegistration> registrations = registrationRepository
                .findByCourseSectionIdAndStudentIdIn(dto.getCourseSectionId(), studentIds);

        if (registrations.size() != studentIds.size()) {
            throw new IllegalArgumentException("some student not sign in ");
        }

        Map<Long, Double> studentGradeMap = dto.getStudentGrades().stream()
                .collect(Collectors.toMap(StudentGradeDto::getStudentId, StudentGradeDto::getGrade));

        registrations.forEach(reg -> {
            reg.setScore(studentGradeMap.get(reg.getStudent().getId()));
        });

        registrationRepository.saveAll(registrations);
    }


    public TermGradeOutDto getStudentTermGrades(Long studentId, Long termId) {
        List<CourseSectionRegistration> registrations =
                registrationRepository.findByStudentIdAndCourseSection_Term_Id(studentId, termId);

        List<CourseGradeInfoDto> courseInfos = buildCourseInfoList(registrations);
        double gpa = calculateTermGPA(registrations);

        TermGradeOutDto result = new TermGradeOutDto();
        result.setCourses(courseInfos);
        result.setGpa(gpa);
        return result;
    }

    private double calculateTermGPA(List<CourseSectionRegistration> registrations) {
        double totalWeightedGrade = 0;
        int totalUnits = 0;

        for (CourseSectionRegistration reg : registrations) {
            Double grade = reg.getScore();
            if (grade != null) {
                int units = reg.getCourseSection().getCourse().getUnits();
                totalWeightedGrade += grade * units;
                totalUnits += units;
            }
        }

        return totalUnits > 0 ? totalWeightedGrade / totalUnits : 0.0;
    }

    private List<CourseGradeInfoDto> buildCourseInfoList(List<CourseSectionRegistration> registrations) {
        List<CourseGradeInfoDto> courseInfos = new ArrayList<>();

        for (CourseSectionRegistration reg : registrations) {
            CourseSection section = reg.getCourseSection();
            Course course = section.getCourse();
            Double grade = reg.getScore();

            courseInfos.add(new CourseGradeInfoDto(
                    section.getId(),
                    course.getTitle(),
                    course.getUnits(),
                    section.getInstructor().getUser().getName(),
                    grade
            ));
        }

        return courseInfos;
    }

    public TranscriptSummaryDto getTranscriptSummary(Long studentId) {
        Student student = studentRepository.getById(studentId);

        Double overallGpa = registrationRepository.calculateOverallGPA(student);
        List<TermGpaDto> termGpas = registrationRepository.calculateAllTermGPAs(student);

        var transcriptSummaryDto = new TranscriptSummaryDto();
        transcriptSummaryDto.setTerms(termGpas);
        transcriptSummaryDto.setTotalGpa(overallGpa);
        return transcriptSummaryDto;
    }
}
