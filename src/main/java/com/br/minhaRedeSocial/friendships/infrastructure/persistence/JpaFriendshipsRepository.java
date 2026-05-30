package com.br.minhaRedeSocial.friendships.infrastructure.persistence;


import com.br.minhaRedeSocial.friendships.domain.entity.Friendship;
import com.br.minhaRedeSocial.friendships.domain.enums.FriendshipStatus;
import com.br.minhaRedeSocial.user.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JpaFriendshipsRepository
        extends JpaRepository<Friendship, Long> {

    boolean existsBySenderAndReceiver(
            User sender,
            User receiver
    );

    List<Friendship> findBySenderIdOrReceiverId(
            Long senderId,
            Long receiverId
    );
    List<Friendship> findByReceiverIdAndStatus(
            Long receiverId,
            FriendshipStatus status
    );
}
