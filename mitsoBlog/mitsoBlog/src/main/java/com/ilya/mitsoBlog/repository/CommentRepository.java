package com.ilya.mitsoBlog.repository;

import com.ilya.mitsoBlog.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Получение всех комментариев по ID поста
    List<Comment> findByPostId(Long postId);
}