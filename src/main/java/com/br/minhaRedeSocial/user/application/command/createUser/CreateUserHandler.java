package com.br.minhaRedeSocial.user.application.command.createUser;

import com.br.minhaRedeSocial.exception.BusinessException;
import com.br.minhaRedeSocial.user.Infrastrucuture.persistence.JpaUserRepository;
import com.br.minhaRedeSocial.user.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreateUserHandler {

    private final JpaUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public void handle(CreateUserCommand command) {

        if (repository.existsByEmail(command.email())) {
            throw new BusinessException("Email already exists");
        }

        User user = User.builder()
                .fullName(command.fullName())
                .email(command.email())
                .nickname(command.nickname())
                .birthDate(command.birthDate())
                .password(passwordEncoder.encode(command.password()))
                .profileImage(command.profileImage())
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(user);
    }
}