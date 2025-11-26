package com.ilya.mitsoBlog.service;

import com.ilya.mitsoBlog.model.Comment;
import com.ilya.mitsoBlog.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    @Autowired
    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    // Создание комментария
    public Comment createComment(Comment comment) {
        return commentRepository.save(comment);
    }

    // Получение всех комментариев по ID поста
    public List<Comment> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostId(postId);
    }

    // Получение комментария по ID
    public Optional<Comment> getCommentById(Long id) {
        return commentRepository.findById(id);
    }

    // Обновление комментария
    public Comment updateComment(Comment comment) {
        return commentRepository.save(comment);
    }

    // Удаление комментария по ID
    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }
}