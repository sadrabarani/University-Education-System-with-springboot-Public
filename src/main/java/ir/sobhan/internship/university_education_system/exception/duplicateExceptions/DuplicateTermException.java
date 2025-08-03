package ir.sobhan.internship.university_education_system.exception.duplicateExceptions;

public class DuplicateTermException extends RuntimeException{
    public DuplicateTermException() {
    }

    public DuplicateTermException(String message) {
        super(message);
    }
}
