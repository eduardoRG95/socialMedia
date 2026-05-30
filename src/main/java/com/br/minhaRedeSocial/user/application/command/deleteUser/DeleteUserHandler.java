package com.br.minhaRedeSocial.user.application.command.deleteUser;

import com.br.minhaRedeSocial.exception.BusinessException;
import com.br.minhaRedeSocial.user.Infrastrucuture.persistence.JpaUserRepository;
import com.br.minhaRedeSocial.user.application.command.createUser.CreateUserCommand;
import com.br.minhaRedeSocial.user.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DeleteUserHandler {

    private final JpaUserRepository repository;

    public void handle(Long id) {

        var userSocialMedia = repository
                .findById(id)
                .orElseThrow(() ->
                        new BusinessException("Usuário não encontrado"));

        repository.delete(userSocialMedia);
    }
}
