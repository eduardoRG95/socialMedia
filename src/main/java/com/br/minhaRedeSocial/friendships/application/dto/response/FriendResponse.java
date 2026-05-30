package com.br.minhaRedeSocial.friendships.application.dto.response;

import java.util.List;

public record FriendResponse(
        Long id,
        String fullName,
        String nickname,
        String profileImage
) {
}
