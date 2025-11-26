package com.ilya.mitsoBlog.controller;

import com.ilya.mitsoBlog.model.Comment;
import com.ilya.mitsoBlog.model.Post;
import com.ilya.mitsoBlog.model.User;
import com.ilya.mitsoBlog.service.CommentService;
import com.ilya.mitsoBlog.service.PostService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;
    private final PostService postService;

    @Autowired
    public CommentController(CommentService commentService, PostService postService) {
        this.commentService = commentService;
        this.postService = postService;
    }

    // Создание комментария
    @PostMapping("/post/{postId}")
    public ResponseEntity<Comment> createComment(@RequestBody Comment comment, @PathVariable Long postId) {
        Post post = postService.getPostById(postId).orElseThrow(() -> new EntityNotFoundException("Post not found"));;
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        comment.setPost(post);
        comment.setAuthor(currentUser);

        Comment createdComment = commentService.createComment(comment);
        return ResponseEntity.ok(createdComment);
    }

    // Получение всех комментариев по ID поста
    @GetMapping("/post/{postId}")
    public ResponseEntity<List<Comment>> getCommentsByPostId(@PathVariable Long postId) {
        List<Comment> comments = commentService.getCommentsByPostId(postId);
        return ResponseEntity.ok(comments);
    }

    // Получение комментария по ID
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long id) {
        return commentService.getCommentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Обновление комментария
    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(@PathVariable Long id, @RequestBody Comment comment) {
        Comment commentData = commentService.getCommentById(id).orElseThrow(() -> new EntityNotFoundException("Comment not found"));;
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(!Objects.equals(commentData.getAuthor().getId(), currentUser.getId())){
            throw new EntityNotFoundException("User is not author of this comment");
        }
        comment.setPost(commentData.getPost());
        comment.setAuthor(currentUser);
        comment.setId(id);

        return ResponseEntity.ok(commentService.updateComment(comment));
    }

    // Удаление комментария
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        if (!commentService.getCommentById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
}