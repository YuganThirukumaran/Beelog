package com.Xylem.Beelog.controller;

import com.Xylem.Beelog.entity.Comment;
import com.Xylem.Beelog.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentController {

    final private CommentService commentService;

    CommentController(CommentService commentService){
        this.commentService = commentService;
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<Comment>> returnComments(@PathVariable Long postId){
        List<Comment> comments = commentService.getCommentsByPost(postId);
        if(comments.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(comments);
    }

    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<Comment> newComment(@Valid @PathVariable Long postId, @RequestBody Comment comment){
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.createComment(comment,postId));
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id){
        if(commentService.deleteCommentById(id)){
            return ResponseEntity.status(HttpStatus.OK).build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
