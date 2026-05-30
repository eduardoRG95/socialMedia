package com.br.minhaRedeSocial.user.application.dto.response;

import java.time.LocalDate;

public record GetProfileResponse(

        Long id,
        String fullName,
        String email,
        String nickname,
        LocalDate birthDate,
        String profileImage
) {
}
