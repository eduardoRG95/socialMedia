package com.br.minhaRedeSocial.friendships.application.dto.response;

import java.util.List;

public record GetFriendsResponse(
        List<FriendResponse> friends
) {
}