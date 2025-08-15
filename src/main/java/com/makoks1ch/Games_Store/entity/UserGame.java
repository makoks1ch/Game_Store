package com.makoks1ch.Games_Store.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "user_games")
public class UserGame {

    @EmbeddedId
    private UserGameId id;

    @ManyToOne
    @MapsId("gameId")
    @JoinColumn(name = "game_id", referencedColumnName = "id")
    Game game;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    User user;

    public UserGame() {
    }

    public UserGame(UserGameId id, Game game, User user) {
        this.id = id;
        this.game = game;
        this.user = user;
    }

    public UserGameId getId() {
        return id;
    }

    public void setId(UserGameId id) {
        this.id = id;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

