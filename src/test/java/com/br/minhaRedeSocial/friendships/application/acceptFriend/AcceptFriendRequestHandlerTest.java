package com.br.minhaRedeSocial.friendships.application.acceptFriend;
import com.br.minhaRedeSocial.exception.BusinessException;
import com.br.minhaRedeSocial.friendships.application.command.acceptFriend.AcceptFriendRequestCommand;
import com.br.minhaRedeSocial.friendships.application.command.acceptFriend.AcceptFriendRequestHandler;
import com.br.minhaRedeSocial.friendships.domain.entity.Friendship;
import com.br.minhaRedeSocial.friendships.domain.enums.FriendshipStatus;
import com.br.minhaRedeSocial.friendships.infrastructure.persistence.JpaFriendshipsRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AcceptFriendRequestHandlerTest {

    @Mock
    private JpaFriendshipsRepository friendshipRepository;

    @InjectMocks
    private AcceptFriendRequestHandler handler;

    @Test
    void deveria_aceitar_solicitacao_de_amizade() {

        var friendshipId = 1L;
        var friendship = new Friendship();
        var command = new AcceptFriendRequestCommand(friendshipId, true);

        when(friendshipRepository.findById(friendshipId))
                .thenReturn(Optional.of(friendship));

        handler.handle(command);

        assertThat(friendship.getStatus()).isEqualTo(FriendshipStatus.ACCEPTED);
        verify(friendshipRepository).save(friendship);
    }

    @Test
    void deveria_bloquear_solicitacao_de_amizade() {
        var friendshipId = 2L;
        var friendship = new Friendship();
        var command = new AcceptFriendRequestCommand(friendshipId, false);

        when(friendshipRepository.findById(friendshipId))
                .thenReturn(Optional.of(friendship));

        handler.handle(command);

        assertThat(friendship.getStatus()).isEqualTo(FriendshipStatus.BLOCKED);
        verify(friendshipRepository).save(friendship);
    }

    @Test
    void deveria_lancar_excecao_quando_solicitacao_nao_encontrada() {

        var friendshipId = 900L;
        var command = new AcceptFriendRequestCommand(friendshipId, true);

        when(friendshipRepository.findById(friendshipId))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> handler.handle(command))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Solicitação não encontrada");

        verify(friendshipRepository, never()).save(any());
    }
}