package com.github.gabrielsmartins.wallet.infrastructure.http.controller;

import com.github.gabrielsmartins.wallet.application.useCase.CreateUserUseCase;
import com.github.gabrielsmartins.wallet.application.useCase.GetUserDetailsUseCase;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import com.github.gabrielsmartins.wallet.infrastructure.http.dto.request.CreateUserRequest;
import com.github.gabrielsmartins.wallet.infrastructure.http.dto.response.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final GetUserDetailsUseCase getUserDetailsUseCase;
    private final PasswordEncoder passwordEncoder;

    public UserController(CreateUserUseCase createUserUseCase, GetUserDetailsUseCase getUserDetailsUseCase, PasswordEncoder passwordEncoder) {
        this.createUserUseCase = createUserUseCase;
        this.getUserDetailsUseCase = getUserDetailsUseCase;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    public ResponseEntity<Void> createUser(@RequestBody @Valid CreateUserRequest request) {

        var encodedPassword = passwordEncoder.encode(request.password());

        createUserUseCase.execute(CreateUserRequest.toInput(request, encodedPassword));

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getUserDetails(@RequestAttribute("userId") UUID userId) {

        var user = getUserDetailsUseCase.execute(new UserId(userId));

        return ResponseEntity.ok().body(UserResponse.toUserResponse(user));
    }
}
