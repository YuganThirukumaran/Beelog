package com.Xylem.Beelog.service;

import com.Xylem.Beelog.entity.Comment;

import java.util.List;

public interface CommentService {
    List<Comment> getCommentsByPost(Long post_id);
    Comment createComment(Comment comment,Long post_id);
    boolean deleteCommentById(Long id);
}
