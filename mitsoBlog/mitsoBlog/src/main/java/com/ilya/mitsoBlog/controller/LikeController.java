package com.ilya.mitsoBlog.controller;

import com.ilya.mitsoBlog.model.Like;
import com.ilya.mitsoBlog.model.Post;
import com.ilya.mitsoBlog.model.User;
import com.ilya.mitsoBlog.service.LikeService;
import com.ilya.mitsoBlog.service.PostService;
import com.ilya.mitsoBlog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts/{postId}/likes")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @Autowired
    private PostService postService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<Like>> getLikes(@PathVariable Long postId) {
        Post post = postService.getPostById(postId).orElseThrow(() -> new RuntimeException("Пост не найден"));
        List<Like> likes = likeService.getLikesForPost(post);
        return ResponseEntity.ok(likes);
    }

    @PostMapping
    public ResponseEntity<Void> addLike(@PathVariable Long postId) {
        Post post = postService.getPostById(postId).orElseThrow(() -> new RuntimeException("Пост не найден"));
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        likeService.addLike(post, currentUser);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> removeLike(@PathVariable Long postId) {
        Post post = postService.getPostById(postId).orElseThrow(() -> new RuntimeException("Пост не найден"));
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        likeService.removeLike(post, currentUser);
        return ResponseEntity.noContent().build();
    }
}