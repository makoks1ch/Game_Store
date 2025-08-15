package com.makoks1ch.Games_Store.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "dlc")
    private String dlc;

//    @Column(name = "platform")
//    private String[] platform;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "pegiRating")
    private Long pegiRating;

    @OneToMany(mappedBy = "game")
    List<UserGame> userGames;

    public Game() {
    }

    public Game(Long id, String name, BigDecimal price, String dlc, LocalDate releaseDate, Long pegiRating, List<UserGame> userGames) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.dlc = dlc;
        this.releaseDate = releaseDate;
        this.pegiRating = pegiRating;
        this.userGames = userGames;
    }

    public String getDlc() {
        return dlc;
    }

    public void setDlc(String dlc) {
        this.dlc = dlc;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }


    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Long getPegiRating() {
        return pegiRating;
    }

    public void setPegiRating(Long pegiRating) {
        this.pegiRating = pegiRating;
    }

    public List<UserGame> getUserGames() {
        return userGames;
    }

    public void setUserGames(List<UserGame> userGames) {
        this.userGames = userGames;
    }
}
