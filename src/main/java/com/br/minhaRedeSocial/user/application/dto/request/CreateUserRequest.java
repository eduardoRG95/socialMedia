package com.br.minhaRedeSocial.user.application.dto.request;

import com.br.minhaRedeSocial.user.application.command.createUser.CreateUserCommand;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateUserRequest(

        @NotBlank
        @Size(max = 255)
        String fullName,

        @NotBlank
        @Email
        @Size(max = 255)
        String email,

        @Size(max = 50)
        String nickname,

        @NotNull
        LocalDate birthDate,

        @NotBlank
        @Size(max = 128)
        String password,

        @Size(max = 512)
        String profileImage
) {
        public CreateUserCommand toCommand() {
                return new CreateUserCommand(
                        fullName,
                        email,
                        nickname,
                        birthDate,
                        password,
                        profileImage
                );
        }
}