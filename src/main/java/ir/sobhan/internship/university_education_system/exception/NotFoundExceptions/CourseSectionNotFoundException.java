package ir.sobhan.internship.university_education_system.exception.NotFoundExceptions;

public class CourseSectionNotFoundException extends RuntimeException {
    public CourseSectionNotFoundException() {
    }

    public CourseSectionNotFoundException(String message) {
        super(message);
    }
}
