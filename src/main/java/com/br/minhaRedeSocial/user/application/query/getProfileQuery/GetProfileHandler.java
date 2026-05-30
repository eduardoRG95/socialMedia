package com.br.minhaRedeSocial.user.application.query.getProfileQuery;

import com.br.minhaRedeSocial.exception.NotFoundException;
import com.br.minhaRedeSocial.user.Infrastrucuture.persistence.JpaUserRepository;
import com.br.minhaRedeSocial.user.application.dto.response.GetProfileResponse;
import com.br.minhaRedeSocial.user.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetProfileHandler {

    private final JpaUserRepository repository;

    public GetProfileResponse handle(GetProfileQuery query) {

        User user = repository.findById(query.Id())
                .orElseThrow(() ->
                        new NotFoundException("User not found"));

        return new GetProfileResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getNickname(),
                user.getBirthDate(),
                user.getProfileImage()
        );
    }
}
