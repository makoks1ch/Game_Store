package com.makoks1ch.Games_Store.controller;

import com.makoks1ch.Games_Store.dto.response.UserGetAllByResponse;
import com.makoks1ch.Games_Store.service.GameService;
import com.makoks1ch.Games_Store.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    private final GameService gameService;

//    public UserController(UserService userService, GameService gameService) {
//        this.userService = userService;
//        this.gameService = gameService;
//    }

    @GetMapping
    public ResponseEntity<List<UserGetAllByResponse>> getAllBy(
            @Valid @RequestParam Long userId
    ) {
        var user = userService.getBy(userId).orElseThrow(IllegalStateException::new);

        var userGameIds = user.getUserGames().stream().map(userGame -> userGame.getId().getGameId()).toList();

        return ResponseEntity.ok(gameService.getAllBy(userGameIds).stream().map(game -> new UserGetAllByResponse(
                game.getName(), game.getPrice(), game.getDlc(), game.getReleaseDate(), game.getPegiRating()
        )).toList());
    }
}
