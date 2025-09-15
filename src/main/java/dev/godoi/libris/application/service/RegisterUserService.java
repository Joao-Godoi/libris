package dev.godoi.libris.application.service;

import dev.godoi.libris.adapters.in.rest.dto.request.UserRegisterModelRequest;
import dev.godoi.libris.adapters.in.rest.dto.response.UserModelResponse;
import dev.godoi.libris.application.port.out.persistence.UserRepository;
import dev.godoi.libris.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterUserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserModelResponse register(UserRegisterModelRequest request) {
        if (userRepository.existsByEmail(request.getEmail()))
            throw new IllegalArgumentException("Email already in use");
        if (userRepository.existsByCpf(request.getCpf()))
            throw new IllegalArgumentException("CPF already in use");

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .cpf(request.getCpf())
                .rg(request.getRg())
                .address(request.getAddress())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        User saved = userRepository.save(user);

        return UserModelResponse.builder()
                .id(saved.getId())
                .firstName(saved.getFirstName())
                .lastName(saved.getLastName())
                .email(saved.getEmail())
                .cpf(saved.getCpf())
                .rg(saved.getRg())
                .address(saved.getAddress())
                .phone(saved.getPhone())
                .build();
    }
}
