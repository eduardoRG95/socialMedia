package com.br.minhaRedeSocial.user.application.command.updateUser;

import java.time.LocalDate;

public record UpdateUserCommand (
        Long id,
        String fullName,
        String nickname,
        LocalDate birthDate,
        String profileImage
) {
}
