package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.InstructorRepository;
import ir.sobhan.internship.university_education_system.Dao.StaffRepository;
import ir.sobhan.internship.university_education_system.Dao.StudentRepository;
import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.DtoInput.userDtoInput.UserRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.Student;
import ir.sobhan.internship.university_education_system.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j

public class UserService {

    private final UserRepository userRepository;
    private final InstructorRepository instructorRepository;
    private final StaffRepository staffRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerUser(UserRegisterInputDto dto) {
        if (usernameExists(dto.getUsername())) {
            log.error("Username already exists.");
        }
        if (phoneExists(dto.getPhoneNumber())) {
            log.error("Phone number already exists.");
        }
        if (nationalIdExists(dto.getNationalId())) {
            log.error("nationalId already exists.");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setName(dto.getName());
        user.setPhone(dto.getPhoneNumber());
        user.setNationalId(dto.getNationalId());
        user.setActive(false);

        userRepository.save(user);
    }

    private boolean usernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    private boolean phoneExists(String phone) {
        return userRepository.existsByPhone(phone);
    }

    private boolean nationalIdExists(String nationalId) {
        return userRepository.existsByNationalId(nationalId);
    }
}




//public class UserService {
//
//    private final StudentRepository studentRepository;
//    private final InstructorRepository instructorRepository;
//    private final StaffRepository staffRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    // ✅ Check if username exists across all users
//    public boolean usernameExists(String username) {
//        return studentRepository.existsByUsername(username)
//                || instructorRepository.existsByUsername(username)
//                || staffRepository.existsByUsername(username);
//    }
//
//    // ✅ Find user by username for login (returns Object, you can customize later)
//    public Optional<Object> findByUsername(String username) {
//        Optional<?> student = studentRepository.findByUsername(username);
//        if (student.isPresent()) return Optional.of(student.get());
//
//        Optional<?> instructor = instructorRepository.findByUsername(username);
//        if (instructor.isPresent()) return Optional.of(instructor.get());
//
//        Optional<?> staff = staffRepository.findByUsername(username);
//        return (Optional<Object>) staff.map(Optional::of).orElse(Optional.empty());
//    }
//
//    // ✅ Example password hashing during registration
//    public String hashPassword(String rawPassword) {
//        return passwordEncoder.encode(rawPassword);
//    }
//}
