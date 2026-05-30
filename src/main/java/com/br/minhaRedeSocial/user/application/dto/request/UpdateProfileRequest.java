package com.br.minhaRedeSocial.user.application.dto.request;

import com.br.minhaRedeSocial.user.application.command.createUser.CreateUserCommand;
import com.br.minhaRedeSocial.user.application.command.updateUser.UpdateUserCommand;

import java.time.LocalDate;

public record UpdateProfileRequest (
        Long id,
        String fullName,
        String nickname,
        LocalDate birthDate,
        String profileImage
) {
    public UpdateUserCommand toCommand() {
        return new UpdateUserCommand(
                id,
                fullName,
                nickname,
                birthDate,
                profileImage
        );
    }
}
