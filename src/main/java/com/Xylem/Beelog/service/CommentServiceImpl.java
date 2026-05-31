package com.Xylem.Beelog.service;

import com.Xylem.Beelog.entity.Comment;
import com.Xylem.Beelog.repository.CommentRepository;
import com.Xylem.Beelog.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService{

    final private CommentRepository commentRepository;
    final private PostRepository postRepository;

    public CommentServiceImpl(CommentRepository commentRepository,PostRepository postRepository){
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    @Override
    public List<Comment> getCommentsByPost(Long post_id){
        if(commentRepository.existsByPostId(post_id)){
            return commentRepository.findAllByPostId(post_id);
        }
        return null;
    }

    @Override
    public Comment createComment(Comment comment,Long post_id){
        comment.setPost(postRepository.findById(post_id).orElseThrow(
                () -> new RuntimeException("Post Not Found")
        ));
        return commentRepository.save(comment);
    }

    @Override
    public boolean deleteCommentById(Long id){
        if(commentRepository.existsById(id)){
            commentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
