package ir.sobhan.internship.university_education_system.exception.NotFoundExceptions;

public class UserNotFoundByUsernameException extends Exception {
    public UserNotFoundByUsernameException(String username) {
        super("user not found with this user name : "+username);
    }
}
