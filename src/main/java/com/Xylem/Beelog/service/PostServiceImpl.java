package com.Xylem.Beelog.service;

import com.Xylem.Beelog.entity.Post;
import com.Xylem.Beelog.exception.ResourceNotFoundException;
import com.Xylem.Beelog.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService{

    private final PostRepository postRepository;

    public PostServiceImpl(PostRepository postRepository){
        this.postRepository = postRepository;
    }

    @Override
    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    @Override
    public Post getPostById(Long id){
        return postRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Post with the Given ID :"+id+" Not Found")
        );
    }

    @Override
    public Post createPost(Post post){
        return postRepository.save(post);
    }

    @Override
    public Post updatePost(Post post, Long id){
        if(postRepository.existsById(id)){
            post.setId(id);
            return postRepository.save(post);
        }else{
            throw new ResourceNotFoundException("The ID : "+id+"of the Post You Entered is Not Found");
        }
    }

    @Override
    public boolean deletePost(Long id){
        if(postRepository.existsById(id)){
            postRepository.deleteById(id);
            return true;
        }
        throw new ResourceNotFoundException("The ID : "+id+"of the Post You Entered is Not Found");
    }

}
