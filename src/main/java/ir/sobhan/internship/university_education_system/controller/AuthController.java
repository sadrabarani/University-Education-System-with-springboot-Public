package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.UserNotFoundByUsernameException;
import ir.sobhan.internship.university_education_system.exception.PasswordNotFoundException;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateUserException;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserLoginInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.UserLoginOutputDto;
import ir.sobhan.internship.university_education_system.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> registerUser(@Valid @RequestBody UserRegisterInputDto dto) throws DuplicateUserException {
        authService.registerUser(dto);
        return ResponseEntity.ok(Map.of("message", "User registered successfully."));
    }

    @PostMapping("/login")
    public ResponseEntity<UserLoginOutputDto> login(@Valid @RequestBody UserLoginInputDto dto) throws UserNotFoundByUsernameException, PasswordNotFoundException {
        return ResponseEntity.ok(authService.login(dto));
    }
}
