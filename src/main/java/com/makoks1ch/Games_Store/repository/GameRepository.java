package com.makoks1ch.Games_Store.repository;

import com.makoks1ch.Games_Store.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}
