package com.makoks1ch.Games_Store.service;

import com.makoks1ch.Games_Store.entity.User;

import java.util.Optional;

public interface UserService {

    Optional<User> getBy(Long id);
}
