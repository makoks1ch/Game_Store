package com.makoks1ch.Games_Store.service.impl;

import com.makoks1ch.Games_Store.entity.Game;
import com.makoks1ch.Games_Store.repository.GameRepository;
import com.makoks1ch.Games_Store.service.GameService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;

    public GameServiceImpl(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public List<Game> getAllBy(List<Long> ids) {
        return gameRepository.findAllById(ids);
    }
}
