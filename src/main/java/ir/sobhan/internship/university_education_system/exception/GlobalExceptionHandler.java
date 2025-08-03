package ir.sobhan.internship.university_education_system.exception;

import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.*;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateCourseException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateInstructorException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateStudentException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateTermException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleIllegalState(IllegalStateException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAll(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong."+ex.getMessage());
    }

    @ExceptionHandler(UserNotFoundByUsernameException.class)
    public ResponseEntity<String> handleuserNotFound(UserNotFoundByUsernameException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRunTimeException(RuntimeException exception){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exception.getMessage());
    }


    @ExceptionHandler({DuplicateCourseException.class, DuplicateInstructorException.class,
            DuplicateStudentException.class, DuplicateTermException.class})
    public ResponseEntity<Map<String, String>> handleDuplicateExceptions(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler({UserHasRoleException.class})
    public ResponseEntity<Map<String, String>> handleUserHasRoleException(Exception ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", ex.getMessage()));
    }
    @ExceptionHandler({CourseNotFoundExeption.class, InstructorNotFoundException.class,
            StudentNotFoundExeption.class, TermNotFoundExeption.class,
            UserNotFoundByIdException.class , CourseNotFoundExeption.class})
    public ResponseEntity<Map<String, String>> handleNotFoundExceptions(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<Map<String, String>> handleUnauthorizedException(UnauthorizedException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Access Denied. You are not authorized to perform this action."));
    }

}
