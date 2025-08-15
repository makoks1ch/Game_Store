package com.makoks1ch.Games_Store.service;

import com.makoks1ch.Games_Store.entity.Game;

import java.util.List;

public interface GameService {

    List<Game> getAllBy(List<Long> ids);
}
