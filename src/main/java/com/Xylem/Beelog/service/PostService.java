package com.Xylem.Beelog.service;

import com.Xylem.Beelog.entity.Post;

import java.util.List;

public interface PostService {
    List<Post> getAllPosts();
    Post createPost(Post post);
    Post getPostById(Long id);
    Post updatePost(Post post,Long id);
    boolean deletePost(Long id);
}
