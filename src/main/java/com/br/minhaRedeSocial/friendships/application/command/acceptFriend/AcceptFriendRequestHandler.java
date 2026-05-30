package com.br.minhaRedeSocial.friendships.application.command.acceptFriend;

import com.br.minhaRedeSocial.exception.BusinessException;
import com.br.minhaRedeSocial.friendships.domain.enums.FriendshipStatus;
import com.br.minhaRedeSocial.friendships.infrastructure.persistence.JpaFriendshipsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AcceptFriendRequestHandler {

    private final JpaFriendshipsRepository friendshipRepository;

    public void handle(AcceptFriendRequestCommand command) {

        var friendship = friendshipRepository
                .findById(command.friendshipId())
                .orElseThrow(() ->
                        new BusinessException("Solicitação não encontrada"));

        friendship.setStatus(command.accept() ? FriendshipStatus.ACCEPTED : FriendshipStatus.BLOCKED);

        friendshipRepository.save(friendship);
    }
}