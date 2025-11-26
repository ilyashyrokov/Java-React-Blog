package com.ilya.mitsoBlog.controller;

import com.ilya.mitsoBlog.model.Post;
import com.ilya.mitsoBlog.model.User;
import com.ilya.mitsoBlog.service.PostService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    // Создание поста
    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long userId = currentUser.getId();
        User author = new User();
        author.setId(userId);

        post.setAuthor(author);

        Post createdPost = postService.createPost(post);
        return ResponseEntity.ok(createdPost);
    }

    // Получение всех постов
    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    // Получение постов по ID автора
    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<Post>> getPostsByAuthorId(@PathVariable Long authorId) {
        return ResponseEntity.ok(postService.getPostsByAuthorId(authorId));
    }

    // Получение всех утвержденных постов
    @GetMapping("/approved")
    public ResponseEntity<List<Post>> getApprovedPosts() {
        return ResponseEntity.ok(postService.getApprovedPosts());
    }

    // Получение поста по ID
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        return postService.getPostById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Обновление поста
    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Long id, @RequestBody Post post) {
        Post postData = postService.getPostById(id).orElseThrow(() -> new EntityNotFoundException("Post not found"));;
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(!Objects.equals(postData.getAuthor().getId(), currentUser.getId())){
            throw new EntityNotFoundException("User is not author of this post");
        }

        post.setAuthor(currentUser);
        post.setId(id);

        return ResponseEntity.ok(postService.updatePost(post));
    }

    // Удаление поста
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        if (!postService.getPostById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}