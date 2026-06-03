package com.Xylem.Beelog.service;

import com.Xylem.Beelog.entity.Comment;
import com.Xylem.Beelog.exception.ResourceNotFoundException;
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
        return commentRepository.findAllByPostId(post_id);
    }

    @Override
    public Comment createComment(Comment comment,Long post_id){
        comment.setPost(postRepository.findById(post_id).orElseThrow(
                () -> new ResourceNotFoundException("The ID : "+post_id+"of the Post You Entered is Not Found")
        ));
        return commentRepository.save(comment);
    }

    @Override
    public boolean deleteCommentById(Long id){
        if(commentRepository.existsById(id)){
            commentRepository.deleteById(id);
            return true;
        }
        throw new ResourceNotFoundException("The ID : "+id+"of the Post You Entered is Not Found");
    }
}
