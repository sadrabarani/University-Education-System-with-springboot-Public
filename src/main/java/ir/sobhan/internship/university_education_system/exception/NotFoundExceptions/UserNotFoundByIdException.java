package ir.sobhan.internship.university_education_system.exception.NotFoundExceptions;


public class UserNotFoundByIdException extends RuntimeException {
    public UserNotFoundByIdException(Long id) {
        super("user not found with this user name : "+id);
    }
}
