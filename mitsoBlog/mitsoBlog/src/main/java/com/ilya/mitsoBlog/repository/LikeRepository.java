package com.ilya.mitsoBlog.repository;

import com.ilya.mitsoBlog.model.Like;
import com.ilya.mitsoBlog.model.Post;
import com.ilya.mitsoBlog.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {
    List<Like> findByPost(Post post);
    Optional<Like> findByPostAndUser(Post post, User user);
    void deleteByPostAndUser(Post post, User user);
}