package com.Xylem.Beelog.repository;

import com.Xylem.Beelog.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Long> {
    boolean existsByPostId(Long post_id);
    List<Comment> findAllByPostId(Long post_id);
}
