package com.br.minhaRedeSocial.friendships.application.dto.request;

import com.br.minhaRedeSocial.friendships.application.command.acceptFriend.AcceptFriendRequestCommand;

public record UpdateFriendshipRequest (

        boolean accept,

        long receiverId

)
{
    public AcceptFriendRequestCommand toCommand() {
        return new AcceptFriendRequestCommand(receiverId, accept);
    }
}
