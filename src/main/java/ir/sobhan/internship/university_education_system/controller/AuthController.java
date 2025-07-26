package ir.sobhan.internship.university_education_system.controller;

import ir.sobhan.internship.university_education_system.DtoInput.userDtoInput.UserLoginInputDto;
import ir.sobhan.internship.university_education_system.DtoOutput.UserLoginOutputDto;
import ir.sobhan.internship.university_education_system.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<UserLoginOutputDto> login(@Valid @RequestBody UserLoginInputDto dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}
