package com.makoks1ch.Games_Store.service.impl;

import com.makoks1ch.Games_Store.entity.User;
import com.makoks1ch.Games_Store.repository.UserRepository;
import com.makoks1ch.Games_Store.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Optional<User> getBy(Long id) {
        return userRepository.findById(id);
    }
}
