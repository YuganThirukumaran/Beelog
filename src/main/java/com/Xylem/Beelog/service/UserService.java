package com.Xylem.Beelog.service;


import com.Xylem.Beelog.entity.User;

public interface UserService {
    User createUser(User user);
    User getUserByUsername(String username);
}
