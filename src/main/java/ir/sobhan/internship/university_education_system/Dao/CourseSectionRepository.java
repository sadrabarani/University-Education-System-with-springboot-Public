package ir.sobhan.internship.university_education_system.Dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import ir.sobhan.internship.university_education_system.model.entities.Term;
import ir.sobhan.internship.university_education_system.model.entities.Instructor;
import ir.sobhan.internship.university_education_system.model.entities.CourseSection;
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

    @Query("""
                SELECT cs FROM CourseSection cs
                WHERE (:courseTitle IS NULL OR cs.course.title LIKE %:courseTitle%)
                  AND (:instructorName IS NULL OR cs.instructor.user.name LIKE %:instructorName%)
                  AND (:termId IS NULL OR cs.term.id = :termId)
            """)
    List<CourseSection> findByFilters(
            @Param("courseTitle") String courseTitle,
            @Param("instructorName") String instructorName,
            @Param("termId") Long termId
    );

    @Query("""
    SELECT cs FROM CourseSection cs
    WHERE cs.term.id = :termId
      AND (:courseTitle IS NULL OR LOWER(cs.course.title) LIKE LOWER(CONCAT('%', :courseTitle, '%')))
      AND (:instructorName IS NULL OR LOWER(cs.instructor.user.name) LIKE LOWER(CONCAT('%', :instructorName, '%'))) 
""")
    Page<CourseSection> findByTermIdAndFilters(
            @Param("termId") Long termId,
            @Param("courseTitle") String courseTitle,
            @Param("instructorName") String instructorName,
            Pageable pageable
    );


}
