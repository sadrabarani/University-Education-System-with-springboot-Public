package ir.sobhan.internship.university_education_system.exception;

public class CourseNotFoundExeption extends RuntimeException{
    public CourseNotFoundExeption() {
    }

    public CourseNotFoundExeption(String message) {
        super(message);
    }
}
