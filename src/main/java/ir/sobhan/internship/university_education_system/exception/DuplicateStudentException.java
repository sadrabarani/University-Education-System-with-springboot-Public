package ir.sobhan.internship.university_education_system.exception;

public class DuplicateStudentException extends RuntimeException{
    public DuplicateStudentException(String message) {
        super(message);
    }
}
