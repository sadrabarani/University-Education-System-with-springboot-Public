package ir.sobhan.internship.university_education_system.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import ir.sobhan.internship.university_education_system.model.Term;
import ir.sobhan.internship.university_education_system.model.Instructor;
import ir.sobhan.internship.university_education_system.model.CourseSection;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseSectionRepository extends JpaRepository<CourseSection, Long> {

    @Query("""
            select cs from CourseSection cs
            where cs.term.id = :termId
            """)
    List<CourseSection> findByTermId(@Param("termId") Long termId);
    List<CourseSection> findByInstructor(Instructor instructor);
    List<CourseSection> findByCourse_Title(String title);

    @Query("SELECT cs FROM CourseSection cs WHERE cs.term = :term AND cs.term.open = true")
    List<CourseSection> findOpenSectionsByTerm(@Param("term") Term term);

    @Query("SELECT COUNT(r) FROM CourseSectionRegistration r WHERE r.courseSection = :section")
    int countRegistrationsBySection(@Param("section") CourseSection section);

    @Query("SELECT cs FROM CourseSection cs JOIN cs.course c JOIN cs.instructor i " +
            "WHERE cs.term = :term " +
            "AND LOWER(c.title) LIKE LOWER(CONCAT('%', :courseTitle, '%')) " +
            "AND LOWER(i.name) LIKE LOWER(CONCAT('%', :instructorName, '%'))")
    List<CourseSection> findByTermAndCourseTitleAndInstructorName(
            @Param("term") Term term,
            @Param("courseTitle") String courseTitle,
            @Param("instructorName") String instructorName);

}
