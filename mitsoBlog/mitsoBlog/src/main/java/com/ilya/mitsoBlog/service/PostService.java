package com.ilya.mitsoBlog.service;

import com.ilya.mitsoBlog.model.Post;
import com.ilya.mitsoBlog.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // Создание поста
    public Post createPost(Post post) {
        return postRepository.save(post);
    }

    // Получение всех постов
    public List<Post> getAllPosts() {
        return postRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    // Получение постов по ID автора
    public List<Post> getPostsByAuthorId(Long authorId) {
        return postRepository.findByAuthorId(authorId, Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    // Получение всех утвержденных постов
    public List<Post> getApprovedPosts() {
        return postRepository.findByIsApproved(true);
    }

    // Получение поста по ID
    public Optional<Post> getPostById(Long id) {
        return postRepository.findById(id);
    }

    // Обновление поста
    public Post updatePost(Post post) {
        return postRepository.save(post);
    }

    // Удаление поста по ID
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }
}
