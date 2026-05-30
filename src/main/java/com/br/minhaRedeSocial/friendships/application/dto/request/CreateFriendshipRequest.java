package com.br.minhaRedeSocial.friendships.application.dto.request;

import com.br.minhaRedeSocial.friendships.application.command.sendFriendRequest.SendFriendRequestCommand;

public record CreateFriendshipRequest(

        long senderId,

        long receiverId

) {
    public SendFriendRequestCommand toCommand() {
        return new SendFriendRequestCommand(senderId, receiverId);
    }
}
