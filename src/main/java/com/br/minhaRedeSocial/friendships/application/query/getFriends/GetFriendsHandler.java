package com.br.minhaRedeSocial.friendships.application.query.getFriends;

import com.br.minhaRedeSocial.friendships.application.dto.response.FriendResponse;
import com.br.minhaRedeSocial.friendships.application.dto.response.GetFriendsResponse;
import com.br.minhaRedeSocial.friendships.domain.enums.FriendshipStatus;
import com.br.minhaRedeSocial.friendships.infrastructure.persistence.JpaFriendshipsRepository;
import com.br.minhaRedeSocial.user.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetFriendsHandler {

    private final JpaFriendshipsRepository repository;

    public GetFriendsResponse handle(GetFriendsQuery query) {

        List<FriendResponse> friends = repository
                .findBySenderIdOrReceiverId(
                        query.SenderId(),
                        query.SenderId()
                )
                .stream()
                .filter(friendship ->
                        friendship.getStatus() == FriendshipStatus.ACCEPTED)
                .map(friendship -> {

                    User friend = friendship.getSender().getId()
                            .equals(query.SenderId())
                            ? friendship.getReceiver()
                            : friendship.getSender();

                    return new FriendResponse(
                            friend.getId(),
                            friend.getFullName(),
                            friend.getNickname(),
                            friend.getProfileImage()
                    );
                })
                .toList();

        return new GetFriendsResponse(friends);
    }
}