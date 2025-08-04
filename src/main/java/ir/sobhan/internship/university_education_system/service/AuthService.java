package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateUserException;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserLoginInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.UserLoginOutputDto;
import ir.sobhan.internship.university_education_system.configuration.CustomUserDetails;
import ir.sobhan.internship.university_education_system.configuration.JwtTokenProvider;
import ir.sobhan.internship.university_education_system.model.entities.Role;
import ir.sobhan.internship.university_education_system.model.entities.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public void registerUser(UserRegisterInputDto dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new DuplicateUserException("Username '" + dto.getUsername() + "' is already taken.");
        }
        if (userRepository.existsByPhone(dto.getPhoneNumber())) {
            throw new DuplicateUserException("Phone number '" + dto.getPhoneNumber() + "' is already registered.");
        }
        if (userRepository.existsByNationalId(dto.getNationalId())) {
            throw new DuplicateUserException("National ID '" + dto.getNationalId() + "' is already registered.");
        }


        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setName(dto.getName());
        user.setRoles(List.of(Role.USER));
        user.setPhone(dto.getPhoneNumber());
        user.setNationalId(dto.getNationalId());
        user.setActive(false);

        boolean isFirstUser = userRepository.count() == 0;

        if (isFirstUser) {
            user.getRoles().add(Role.ADMIN);
            user.setActive(true);
            user.setAdmin(true);
            log.info("First user registered. Assigned ADMIN role.");
        }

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

    public UserLoginOutputDto login(UserLoginInputDto dto) {
        var user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        var userDetails = new CustomUserDetails(user);
        String token = jwtTokenProvider.generateToken(userDetails);
        return new UserLoginOutputDto(token);
    }
}
