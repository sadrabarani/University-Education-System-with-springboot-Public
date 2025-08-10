package ir.sobhan.internship.university_education_system.Dao;

import ir.sobhan.internship.university_education_system.model.entities.CourseSection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseSectionRepository extends JpaRepository<CourseSection, Long> {

    List<CourseSection> findByTermId(@Param("termId") Long termId);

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
