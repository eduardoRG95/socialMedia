package com.br.minhaRedeSocial.friendships.presentation;

import com.br.minhaRedeSocial.friendships.application.command.acceptFriend.AcceptFriendRequestHandler;
import com.br.minhaRedeSocial.friendships.application.command.deleteFriendShip.DeleteFriendshipHandler;
import com.br.minhaRedeSocial.friendships.application.command.sendFriendRequest.SendFriendRequestHandler;
import com.br.minhaRedeSocial.friendships.application.dto.request.CreateFriendshipRequest;
import com.br.minhaRedeSocial.friendships.application.dto.request.UpdateFriendshipRequest;
import com.br.minhaRedeSocial.friendships.application.dto.response.FriendResponse;
import com.br.minhaRedeSocial.friendships.application.dto.response.GetFriendsResponse;
import com.br.minhaRedeSocial.friendships.application.query.getFriends.GetFriendsHandler;
import com.br.minhaRedeSocial.friendships.application.query.getFriends.GetFriendsQuery;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/friendships")
public class FriendshipController {

    private final SendFriendRequestHandler sendFriendRequestHandler;
    private final AcceptFriendRequestHandler acceptFriendRequestHandler;
    private final DeleteFriendshipHandler deleteFriendshipHandler;
    private final GetFriendsHandler getFriendshipHandler;

    public FriendshipController(
            AcceptFriendRequestHandler acceptFriendRequestHandler,
            DeleteFriendshipHandler deleteFriendshipHandler,
            GetFriendsHandler getFriendshipHandler,
            SendFriendRequestHandler sendFriendRequestHandler
    ) {
        this.deleteFriendshipHandler = deleteFriendshipHandler;
        this.acceptFriendRequestHandler = acceptFriendRequestHandler;
        this.getFriendshipHandler = getFriendshipHandler;
        this.sendFriendRequestHandler = sendFriendRequestHandler;
    }

    @PostMapping("/request")
    public ResponseEntity<Void> sendRequest(@Valid @RequestBody CreateFriendshipRequest request) {
        sendFriendRequestHandler.handle(request.toCommand());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<Void> accept(@Valid @RequestBody UpdateFriendshipRequest request) {
        acceptFriendRequestHandler.handle(request.toCommand());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        deleteFriendshipHandler.handle(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/friends")
    public ResponseEntity<GetFriendsResponse> getFriends(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                getFriendshipHandler.handle(
                        new GetFriendsQuery(id)
                )
        );
    }
}