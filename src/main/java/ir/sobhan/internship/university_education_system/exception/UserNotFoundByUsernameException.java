package ir.sobhan.internship.university_education_system.exception;

public class UserNotFoundByUsernameException extends RuntimeException {
    public UserNotFoundByUsernameException(String username) {
        super("user not found with this user name : "+username);
    }
}
