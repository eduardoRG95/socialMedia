package com.br.minhaRedeSocial.friendships.application.command.sendFriendRequest;

public record SendFriendRequestCommand(
        long senderId,
        long receiverId
) {}
