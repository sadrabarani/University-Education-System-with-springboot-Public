package ir.sobhan.internship.university_education_system.Dao;

import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGpaDto;
import ir.sobhan.internship.university_education_system.model.entities.CourseSection;
import ir.sobhan.internship.university_education_system.model.entities.CourseSectionRegistration;
import ir.sobhan.internship.university_education_system.model.entities.Student;
import ir.sobhan.internship.university_education_system.model.entities.Term;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseSectionRegistrationRepository extends JpaRepository<CourseSectionRegistration, Long> {
    List<CourseSectionRegistration> findByStudent(Student student);

    List<CourseSectionRegistration> findByCourseSection(CourseSection courseSection);

    List<CourseSectionRegistration> findByCourseSectionId(Long courseSectionId);

    @Query("SELECT r FROM CourseSectionRegistration r WHERE r.student = :student AND r.courseSection.term = :term")
    List<CourseSectionRegistration> findByStudentAndTerm(
            @Param("student") Student student,
            @Param("term") Term term);

    Optional<CourseSectionRegistration> findByStudentAndCourseSection(Student student, CourseSection courseSection);

    @Query("SELECT AVG(r.score) FROM CourseSectionRegistration r WHERE r.student = :student AND r.courseSection.term = :term")
    Double calculateTermGPA(@Param("student") Student student, @Param("term") Term term);

    @Query("SELECT AVG(r.score) FROM CourseSectionRegistration r WHERE r.student = :student")
    Double calculateOverallGPA(@Param("student") Student student);

    @Query("SELECT COUNT(r) FROM CourseSectionRegistration r WHERE r.courseSection.id = :sectionId")
    int countStudentsByCourseSectionId(@Param("sectionId") Long sectionId);

    boolean existsByCourseSectionAndStudent(CourseSection courseSection, Student student);

    Optional<CourseSectionRegistration> findByCourseSectionIdAndStudentId(Long sectionId, Long studentId);
    List<CourseSectionRegistration> findByCourseSectionIdAndStudentIdIn(Long sectionId, List<Long> studentIds);
    List<CourseSectionRegistration> findByStudentIdAndCourseSection_Term_Id(Long studentId, Long termId);
    List<CourseSectionRegistration> findByStudentIdAndScoreIsNotNull(Long studentId);

    @Query("""
    SELECT new ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGpaDto(r.courseSection.term.id, r.courseSection.term.title, AVG(r.score))
    FROM CourseSectionRegistration r
    WHERE r.student = :student
    GROUP BY r.courseSection.term.id, r.courseSection.term.title
""")
    List<TermGpaDto> calculateAllTermGPAs(@Param("student") Student student);

}
