package com.br.minhaRedeSocial.friendships.application.command.acceptFriend;

public record AcceptFriendRequestCommand(
        Long friendshipId,
        Boolean accept
) {
}
