package com.ilya.mitsoBlog.repository;

import com.ilya.mitsoBlog.model.Post;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Поиск всех постов по автору
    List<Post> findByAuthorId(Long authorId, Sort createdAt);

    // Поиск всех постов с учетом статуса утверждения
    List<Post> findByIsApproved(boolean isApproved);
}