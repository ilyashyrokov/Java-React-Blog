package com.ilya.mitsoBlog.service;

import com.ilya.mitsoBlog.model.Like;
import com.ilya.mitsoBlog.model.Post;
import com.ilya.mitsoBlog.model.User;
import com.ilya.mitsoBlog.repository.LikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikeService {

    @Autowired
    private LikeRepository likeRepository;

    public List<Like> getLikesForPost(Post post) {
        return likeRepository.findByPost(post);
    }

    public void addLike(Post post, User user) {
        if (likeRepository.findByPostAndUser(post, user).isEmpty()) {
            likeRepository.save(new Like(post, user));
        }
    }

    public void removeLike(Post post, User user) {
        likeRepository.findByPostAndUser(post, user).ifPresent(likeRepository::delete);
    }

    public int countLikes(Post post) {
        return likeRepository.findByPost(post).size();
    }
}