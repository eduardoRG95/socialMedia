package com.br.minhaRedeSocial.friendships.application.deleteFriend;


import com.br.minhaRedeSocial.exception.BusinessException;
import com.br.minhaRedeSocial.friendships.application.command.deleteFriendShip.DeleteFriendshipHandler;
import com.br.minhaRedeSocial.friendships.domain.entity.Friendship;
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
class DeleteFriendshipHandlerTest {

    @Mock
    private JpaFriendshipsRepository friendshipRepository;

    @InjectMocks
    private DeleteFriendshipHandler handler;

    @Test
    void deveria_deletar_amizade_com_sucesso() {
        // arrange
        var friendshipId = 1L;
        var friendship = new Friendship();

        when(friendshipRepository.findById(friendshipId))
                .thenReturn(Optional.of(friendship));

        // act
        handler.handle(friendshipId);

        // assert
        verify(friendshipRepository).delete(friendship);
    }

    @Test
    void deveria_lancar_excecao_quando_amizade_nao_encontrada() {
        // arrange
        var friendshipId = 99L;

        when(friendshipRepository.findById(friendshipId))
                .thenReturn(Optional.empty());

        // act & assert
        assertThatThrownBy(() -> handler.handle(friendshipId))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Amizade não encontrada");

        verify(friendshipRepository, never()).delete(any());
    }
}