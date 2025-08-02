package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.DtoInput.StudentCreateInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.StudentOutputDto;
import ir.sobhan.internship.university_education_system.exception.DuplicateStudentException;
import ir.sobhan.internship.university_education_system.exception.StudentNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.model.Student;
import ir.sobhan.internship.university_education_system.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;

    public StudentOutputDto createStudent(StudentCreateInputDto dto) {
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new UserNotFoundByUsernameException(dto.getUsername()));

        if (studentRepository.existsByUserUsername(user.getUsername())) {
            throw new DuplicateStudentException("User already registered as student");
        }

        Student student = new Student();
        student.setStudentId(dto.getStudentId());
        student.setDegree(dto.getDegree());
        student.setStartDate(dto.getStartDate());
        student.setUser(user);
        user.setActive(true);

        studentRepository.save(student);
        userRepository.save(user);

        log.info("Student '{}' created", user.getUsername());
        return mapToDto(student);
    }

    public List<StudentOutputDto> getAll() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    public Optional<StudentOutputDto> getById(Long id) {
        return studentRepository.findById(id).map(this::mapToDto);
    }

    //todo    public StudentOutputDto updateStudent(Long id, StudentUpdateInputDto dto) {
//        Student student = studentRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
//
//        if (dto.getDegree() != null) student.setDegree(dto.getDegree());
//        if (dto.getStartDate() != null) student.setStartDate(dto.getStartDate());
//
//        studentRepository.save(student);
//        return mapToDto(student);
//    }
//
    public boolean delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundExeption("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
        return true;
    }

    private StudentOutputDto mapToDto(Student student) {
        StudentOutputDto dto = new StudentOutputDto();
        dto.setId(student.getId());
        dto.setStudentId(student.getStudentId());
        dto.setDegree(student.getDegree());
        dto.setStartDate(student.getStartDate());
        dto.setUsername(student.getUser().getUsername());
        dto.setName(student.getUser().getName());
        return dto;
    }
}

