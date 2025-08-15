package com.makoks1ch.Games_Store.repository;

import com.makoks1ch.Games_Store.entity.Game;
import com.makoks1ch.Games_Store.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("select u from User u where u.id = :id")
    public List<User> getAllBy(Long id);
}
