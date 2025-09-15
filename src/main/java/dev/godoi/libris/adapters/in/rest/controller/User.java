package dev.godoi.libris.adapters.in.rest.controller;

import dev.godoi.libris.adapters.in.rest.dto.request.UserRegisterModelRequest;
import dev.godoi.libris.adapters.in.rest.dto.response.ErrorResponse;
import dev.godoi.libris.adapters.in.rest.dto.response.UserModelResponse;
import dev.godoi.libris.application.service.RegisterUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class User {

    private final RegisterUserService registerUserService;

    @PostMapping
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegisterModelRequest request) {
        try {
            UserModelResponse response = registerUserService.register(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (IllegalArgumentException ex) {
            ErrorResponse error = ErrorResponse.builder()
                    .message("User registration failed")
                    .details(ex.getMessage())
                    .build();
            return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            ErrorResponse error = ErrorResponse.builder()
                    .message("Unexpected error during user registration")
                    .details(ex.getMessage())
                    .build();
            return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
