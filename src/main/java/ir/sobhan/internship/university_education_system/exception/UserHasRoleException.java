package ir.sobhan.internship.university_education_system.exception;

public class UserHasRoleException extends RuntimeException{
    public UserHasRoleException() {
    }

    public UserHasRoleException(String message) {
        super(message);
    }
}
