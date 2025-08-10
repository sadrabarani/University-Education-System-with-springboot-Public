package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.configuration.JwtTokenProvider;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.exception.PasswordNotFoundException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateUserException;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserLoginInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.UserLoginOutputDto;
import ir.sobhan.internship.university_education_system.model.entities.Role;
import ir.sobhan.internship.university_education_system.model.entities.User;
import ir.sobhan.internship.university_education_system.model.internal.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public void registerUser(UserRegisterInputDto dto) throws DuplicateUserException {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new DuplicateUserException("Username '" + dto.getUsername() + "' is already taken.");
        }
        if (userRepository.existsByPhone(dto.getPhoneNumber())) {
            throw new DuplicateUserException("Phone number '" + dto.getPhoneNumber() + "' is already registered.");
        }
        if (userRepository.existsByNationalId(dto.getNationalId())) {
            throw new DuplicateUserException("National ID '" + dto.getNationalId() + "' is already registered.");
        }


        User user = User.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .nationalId(dto.getNationalId())
                .name(dto.getName())
                .roles(new ArrayList<>())
                .phone(dto.getPhoneNumber())
                .active(false)
                .build();


        List<Role> roles = user.getRoles();
        if (roles == null) {
            roles = new ArrayList<>();
        } else {
            roles = new ArrayList<>(roles);
        }

        roles.add(Role.USER);
        user.setRoles(roles);


        boolean isFirstUser = userRepository.existsByAdminIsTrue();

        if (isFirstUser) {
            user.getRoles().add(Role.ADMIN);
            user.setActive(true);
            user.setAdmin(true);
            log.info("First user registered. Assigned ADMIN role.");
        }

        userRepository.save(user);
    }

    public UserLoginOutputDto login(UserLoginInputDto dto) throws UserNotFoundByUsernameException, PasswordNotFoundException {
        var user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new UserNotFoundByUsernameException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new PasswordNotFoundException("Invalid password");
        }

        var userDetails = new CustomUserDetails(user);
        String token = jwtTokenProvider.generateToken(userDetails);
        return UserLoginOutputDto.of(token);
    }
}
