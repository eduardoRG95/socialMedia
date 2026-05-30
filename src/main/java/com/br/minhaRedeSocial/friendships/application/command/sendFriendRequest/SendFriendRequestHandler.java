package com.br.minhaRedeSocial.friendships.application.command.sendFriendRequest;

import com.br.minhaRedeSocial.exception.BusinessException;
import com.br.minhaRedeSocial.friendships.domain.entity.Friendship;
import com.br.minhaRedeSocial.friendships.infrastructure.persistence.JpaFriendshipsRepository;
import com.br.minhaRedeSocial.user.Infrastrucuture.persistence.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SendFriendRequestHandler {

    private final JpaFriendshipsRepository friendshipRepository;
    private final JpaUserRepository userRepository;

    public void handle(SendFriendRequestCommand command) {

        if(command.receiverId() == command.senderId())
        {
            new BusinessException("Usuário não pode add ele mesmo");
        }

        var sender = userRepository.findById(command.senderId())
                .orElseThrow(() -> new BusinessException("Não encontrado usuário que enviou a solicitação"));

        var receiver = userRepository.findById(command.receiverId())
                .orElseThrow(() -> new BusinessException("Não encontrado usuário que receberia a solicitação"));

        boolean alreadyExists = friendshipRepository
                .existsBySenderAndReceiver(sender, receiver);

        if (alreadyExists) {
            throw new BusinessException("Solicitação de amizade já existe");
        }

        var friendship = new Friendship();
        friendship.setSender(sender);
        friendship.setReceiver(receiver);

        friendshipRepository.save(friendship);
    }
}