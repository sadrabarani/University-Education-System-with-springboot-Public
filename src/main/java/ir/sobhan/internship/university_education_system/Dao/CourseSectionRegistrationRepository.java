package ir.sobhan.internship.university_education_system.Dao;

import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGpaDto;
import ir.sobhan.internship.university_education_system.model.entities.CourseSection;
import ir.sobhan.internship.university_education_system.model.entities.CourseSectionRegistration;
import ir.sobhan.internship.university_education_system.model.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseSectionRegistrationRepository extends JpaRepository<CourseSectionRegistration, Long> {

    List<CourseSectionRegistration> findByCourseSectionId(Long courseSectionId);

    @Query("SELECT AVG(r.score) FROM CourseSectionRegistration r WHERE r.student = :student")
    Double calculateOverallGPA(@Param("student") Student student);

    int countByCourseSectionId(@Param("sectionId") Long sectionId);

    boolean existsByCourseSectionAndStudent(CourseSection courseSection, Student student);

    List<CourseSectionRegistration> findByCourseSectionIdAndStudentIdIn(Long sectionId, List<Long> studentIds);

    List<CourseSectionRegistration> findByStudentIdAndCourseSection_Term_Id(Long studentId, Long termId);

    @Query("""
                SELECT new ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermGpaDto(r.courseSection.term.id, r.courseSection.term.title, AVG(r.score))
                FROM CourseSectionRegistration r
                WHERE r.student = :student
                GROUP BY r.courseSection.term.id, r.courseSection.term.title
            """)
    List<TermGpaDto> calculateAllTermGPAs(@Param("student") Student student);

}
