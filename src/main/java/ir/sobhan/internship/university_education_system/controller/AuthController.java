package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateUserException;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserLoginInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.UserLoginOutputDto;
import ir.sobhan.internship.university_education_system.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegisterInputDto dto) {
        try {
            authService.registerUser(dto);
            return ResponseEntity.ok(Map.of("message", "User registered successfully."));
        } catch (DuplicateUserException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<UserLoginOutputDto> login(@Valid @RequestBody UserLoginInputDto dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}
