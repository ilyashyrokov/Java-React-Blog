package com.ilya.mitsoBlog.repository;

import com.ilya.mitsoBlog.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Найти пользователя по имени пользователя
    Optional<User> findByUsername(String username);

    // Проверить, существует ли пользователь по имени пользователя
    boolean existsByUsername(String username);

    // Найти всех пользователей по роли
    List<User> findByRole(String role);

    // Удалить пользователя по имени пользователя
    void deleteByUsername(String username);
}