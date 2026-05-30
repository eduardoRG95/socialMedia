package com.br.minhaRedeSocial.friendships.application.command.deleteFriendShip;

import com.br.minhaRedeSocial.exception.BusinessException;
import com.br.minhaRedeSocial.friendships.infrastructure.persistence.JpaFriendshipsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteFriendshipHandler {

    private final JpaFriendshipsRepository friendshipRepository;

    public void handle(Long friendshipId) {

        var friendship = friendshipRepository
                .findById(friendshipId)
                .orElseThrow(() ->
                        new BusinessException("Amizade não encontrada"));

        friendshipRepository.delete(friendship);
    }
}