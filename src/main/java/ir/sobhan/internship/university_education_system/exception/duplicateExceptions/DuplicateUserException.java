package ir.sobhan.internship.university_education_system.exception.duplicateExceptions;

public class DuplicateUserException extends RuntimeException {
    public DuplicateUserException() {
    }

    public DuplicateUserException(String message) {
        super(message);
    }
}
