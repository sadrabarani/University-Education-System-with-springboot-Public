package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.InstructorRepository;
import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.DtoInput.InstructorCreateInputDto;
import ir.sobhan.internship.university_education_system.DtoInput.InstructorUpdateInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.InstructorOutputDto;
import ir.sobhan.internship.university_education_system.exception.UserNotFoundByIdException;
import ir.sobhan.internship.university_education_system.model.Instructor;
import ir.sobhan.internship.university_education_system.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class InstructorService {

    private final InstructorRepository instructorRepository;
    private final UserRepository userRepository;

    public void createInstructor(InstructorCreateInputDto dto) {
        // todo بدون چک کردن نقش یا درخواست‌دهنده

        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (instructorRepository.existsByUserUsername(user.getUsername())) {
            log.warn("User already registered as instructor");
            return;
        }

        Instructor instructor = new Instructor();
        instructor.setUser(user);
        instructor.setRank(dto.getRank());

        user.setActive(true);

        instructorRepository.save(instructor);
        userRepository.save(user);

        log.info("Instructor {} created successfully", user.getUsername());
    }

    public List<InstructorOutputDto> getAllInstructors() {
        return instructorRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public Optional<InstructorOutputDto> getInstructorById(Long id) {
        return instructorRepository.findById(id).map(this::mapToDto);
    }

    private InstructorOutputDto mapToDto(Instructor instructor) {
        InstructorOutputDto dto = new InstructorOutputDto();
        dto.setId(instructor.getId());
        dto.setUsername(instructor.getUser().getUsername());
        dto.setName(instructor.getUser().getName());
        dto.setRank(instructor.getRank());
        return dto;
    }

    public void updateInstructor(Long id, InstructorUpdateInputDto dto) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        instructor.setRank(dto.getRank());
        instructorRepository.save(instructor);

        log.info("Instructor {} rank updated to {}", instructor.getUser().getUsername(), dto.getRank());
    }

    public boolean deleteInstructor(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new UserNotFoundByIdException(id);
        }

        instructorRepository.deleteById(id);
        log.info("Instructor with ID {} deleted", id);
        return true;
    }
}
