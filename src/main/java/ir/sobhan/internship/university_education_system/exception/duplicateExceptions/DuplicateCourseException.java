package ir.sobhan.internship.university_education_system.exception.duplicateExceptions;

public class DuplicateCourseException extends RuntimeException{
    public DuplicateCourseException() {
    }

    public DuplicateCourseException(String message) {
        super(message);
    }
}
