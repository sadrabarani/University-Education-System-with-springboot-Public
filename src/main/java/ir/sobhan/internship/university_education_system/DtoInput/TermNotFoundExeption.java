package ir.sobhan.internship.university_education_system.DtoInput;

public class TermNotFoundExeption extends RuntimeException{
    public TermNotFoundExeption(String message) {
        super(message);
    }

    public TermNotFoundExeption() {
    }
}
