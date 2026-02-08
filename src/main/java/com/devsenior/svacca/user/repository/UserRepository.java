package com.devsenior.svacca.user.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.devsenior.svacca.user.model.document.User;

public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByUserName(String userName);

    boolean existsByUserName(String userName);
}
