package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.StudentNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.exception.UserHasRoleException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateStudentException;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.StudentOutputDto;
import ir.sobhan.internship.university_education_system.model.entities.Role;
import ir.sobhan.internship.university_education_system.model.entities.Student;
import ir.sobhan.internship.university_education_system.model.entities.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;

    public StudentOutputDto createStudent(StudentCreateInputDto dto) throws DuplicateStudentException, UserHasRoleException, UserNotFoundByUsernameException {
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new UserNotFoundByUsernameException(dto.getUsername()));

        if (studentRepository.existsByUserUsername(user.getUsername())) {
            throw new DuplicateStudentException("User already registered as student");
        }

        if (user.getRoles().contains(Role.STAFF) || user.getRoles().contains(Role.ADMIN)) {
            throw new UserHasRoleException("user has other roles");
        }

        Student student = Student.builder()
                .studentId(dto.getStudentId())
                .startDate(dto.getStartDate())
                .degree(dto.getDegree())
                .user(user)
                .build();

        user.setActive(true);

        List<Role> roles = user.getRoles();
        if (roles == null) {
            roles = new ArrayList<>();
        } else {
            roles = new ArrayList<>(roles);
        }
        roles.add(Role.STUDENT);
        user.setRoles(roles);

        studentRepository.save(student);
        userRepository.save(user);

        log.info("Student '{}' created", user.getUsername());
        return mapToDto(student);
    }

    public Page<StudentOutputDto> getAll(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(this::mapToDto);
    }

    public StudentOutputDto getById(Long id) throws StudentNotFoundExeption {
        return studentRepository.findById(id).map(this::mapToDto).orElseThrow( ()-> new StudentNotFoundExeption("student not found"));
    }

    public StudentOutputDto updateStudent(Long id, StudentUpdateInputDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        if (dto.getDegree() != null) student.setDegree(dto.getDegree());
        if (dto.getStartDate() != null) student.setStartDate(dto.getStartDate());

        studentRepository.save(student);
        return mapToDto(student);
    }

    public boolean delete(Long id) throws StudentNotFoundExeption {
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

