package com.br.minhaRedeSocial.user.presentation;

import com.br.minhaRedeSocial.user.application.command.createUser.CreateUserCommand;
import com.br.minhaRedeSocial.user.application.command.createUser.CreateUserHandler;
import com.br.minhaRedeSocial.user.application.command.deleteUser.DeleteUserHandler;
import com.br.minhaRedeSocial.user.application.command.updateUser.UpdateUserCommand;
import com.br.minhaRedeSocial.user.application.command.updateUser.UpdateUserHandler;
import com.br.minhaRedeSocial.user.application.dto.request.CreateUserRequest;
import com.br.minhaRedeSocial.user.application.dto.request.UpdateProfileRequest;
import com.br.minhaRedeSocial.user.application.dto.response.GetProfileResponse;
import com.br.minhaRedeSocial.user.application.query.getProfileQuery.GetProfileHandler;
import com.br.minhaRedeSocial.user.application.query.getProfileQuery.GetProfileQuery;
import com.br.minhaRedeSocial.user.application.query.getProfileQuery.GetProfileQuery;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserHandler createUserHandler;
    private final DeleteUserHandler deleteUserHandler;
    private final GetProfileHandler getProfileHandler;
    private final UpdateUserHandler updateUserHandler;

    @PostMapping
    public ResponseEntity<Void> create(
            @Valid @RequestBody CreateUserRequest request) {

        createUserHandler.handle(request.toCommand());

        return ResponseEntity.status(201).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        deleteUserHandler.handle(id);

        return ResponseEntity.noContent().build();
    }


    @GetMapping("/{id}")
    public ResponseEntity<GetProfileResponse> getProfile(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                getProfileHandler.handle(
                        new GetProfileQuery(id)
                )
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<UpdateProfileRequest> update(
            @PathVariable Long id,
            @RequestBody UpdateProfileRequest request) {

        var response = updateUserHandler.handle(
                new UpdateUserCommand(
                        id,
                        request.fullName(),
                        request.nickname(),
                        request.birthDate(),
                        request.profileImage()
                )
        );

        return ResponseEntity.status(201).build();
    }
}
