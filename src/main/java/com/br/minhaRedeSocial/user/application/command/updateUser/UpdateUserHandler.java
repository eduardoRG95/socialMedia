package com.br.minhaRedeSocial.user.application.command.updateUser;


import com.br.minhaRedeSocial.exception.NotFoundException;
import com.br.minhaRedeSocial.user.Infrastrucuture.persistence.JpaUserRepository;
import com.br.minhaRedeSocial.user.application.dto.response.GetProfileResponse;
import com.br.minhaRedeSocial.user.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateUserHandler {

    private final JpaUserRepository repository;

    public GetProfileResponse handle(
            UpdateUserCommand command) {

        User user = repository.findById(command.id())
                .orElseThrow(() ->
                        new NotFoundException("User not found"));

        user.setFullName(command.fullName());
        user.setNickname(command.nickname());
        user.setBirthDate(command.birthDate());
        user.setProfileImage(command.profileImage());

        User updatedUser = repository.save(user);

        return new GetProfileResponse(
                updatedUser.getId(),
                updatedUser.getFullName(),
                updatedUser.getEmail(),
                updatedUser.getNickname(),
                updatedUser.getBirthDate(),
                updatedUser.getProfileImage()
        );
    }
}
