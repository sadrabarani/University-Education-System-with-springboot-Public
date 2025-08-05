package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.InstructorRepository;
import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.exception.*;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.InstructorNotFoundException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByIdException;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateInstructorException;
import ir.sobhan.internship.university_education_system.model.DtoInput.InstructorInputDto.InstructorCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.InstructorInputDto.InstructorUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.InstructorOutputDto;
import ir.sobhan.internship.university_education_system.model.entities.Instructor;
import ir.sobhan.internship.university_education_system.model.entities.Role;
import ir.sobhan.internship.university_education_system.model.entities.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class InstructorService {

    private final InstructorRepository instructorRepository;
    private final UserRepository userRepository;

    public InstructorOutputDto createInstructor(InstructorCreateInputDto dto) {

        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new UserNotFoundByUsernameException(dto.getUsername()));

        if (instructorRepository.existsByUserUsername(user.getUsername())) {
            throw new DuplicateInstructorException("User already registered as instructor");
        }

        if (user.getRoles().contains(Role.STAFF) ||  user.getRoles().contains(Role.ADMIN)) {
            throw new UserHasRoleException("user has other roles");
        }

        Instructor instructor = new Instructor();
        instructor.setUser(user);
        instructor.setRank(dto.getRank());

        user.setActive(true);

        List<Role> roles = user.getRoles();
        if (roles == null) {
            roles = new ArrayList<>();
        } else {
            roles = new ArrayList<>(roles);
        }
        roles.add(Role.INSTRUCTOR);
        user.setRoles(roles);

        user.getRoles().add(Role.INSTRUCTOR);

        instructorRepository.save(instructor);


        userRepository.save(user);

        log.info("Instructor '{}' created successfully", user.getUsername());

        return mapToDto(instructor);
    }

    public List<InstructorOutputDto> getAllInstructors() {
        return instructorRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public Optional<InstructorOutputDto> getInstructorById(Long id) {
        return instructorRepository.findById(id).map(this::mapToDto);
    }


    public InstructorOutputDto updateInstructor(Long id, InstructorUpdateInputDto dto) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new InstructorNotFoundException("Instructor not found with id: " + id));

        instructor.setRank(dto.getRank());

        Instructor updated = instructorRepository.save(instructor);
        log.info("Instructor '{}' rank updated to {}", updated.getUser().getUsername(), updated.getRank());

        return mapToDto(updated);
    }

    public boolean deleteInstructor(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new UserNotFoundByIdException(id);
        }

        instructorRepository.deleteById(id);
        log.info("Instructor with ID {} deleted", id);
        return true;
    }

    private InstructorOutputDto mapToDto(Instructor instructor) {
        InstructorOutputDto dto = new InstructorOutputDto();
        dto.setId(instructor.getId());
        dto.setUsername(instructor.getUser().getUsername());
        dto.setName(instructor.getUser().getName());
        dto.setRank(instructor.getRank());
        return dto;
    }
}
