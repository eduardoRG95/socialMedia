package com.br.minhaRedeSocial.user.application.command.createUser;


import java.time.LocalDate;

public record CreateUserCommand(

        String fullName,
        String email,
        String nickname,
        LocalDate birthDate,
        String password,
        String profileImage
) {
}