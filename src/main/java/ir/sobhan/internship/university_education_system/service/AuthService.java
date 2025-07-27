package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.UserRepository;
import ir.sobhan.internship.university_education_system.DtoInput.userDtoInput.UserLoginInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.UserLoginOutputDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserLoginOutputDto login(UserLoginInputDto dto) {
        var user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

//        if (!user.isActive()) {
//            throw new RuntimeException("User is inactive");
//        }

        // todo شبیه‌سازی تولید توکن — بعداً میشه JWT
        String fakeToken = "Bearer-" + UUID.randomUUID();

        return new UserLoginOutputDto(fakeToken);
    }
}
