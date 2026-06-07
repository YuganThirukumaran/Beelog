package com.Xylem.Beelog.service;

import com.Xylem.Beelog.entity.User;
import com.Xylem.Beelog.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserByUsername(String username){
        return userRepository.findByUsername(username);
    }
}
