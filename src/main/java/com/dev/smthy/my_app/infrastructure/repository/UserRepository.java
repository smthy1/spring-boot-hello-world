package com.dev.smthy.my_app.infrastructure.repository;

import com.dev.smthy.my_app.infrastructure.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//<User, String <- esse carinha aqui é referente ao tipo do Id  >
public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByEmail(String email);

    @Transactional
    String deleteByEmail(String email);
}
