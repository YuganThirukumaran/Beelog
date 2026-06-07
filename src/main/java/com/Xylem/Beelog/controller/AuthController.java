package com.Xylem.Beelog.controller;

import com.Xylem.Beelog.entity.User;
import com.Xylem.Beelog.security.JwtService;
import com.Xylem.Beelog.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final JwtService jwtService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user){
        String hashPassword = bCryptPasswordEncoder.encode(user.getPassword());
        user.setPassword(hashPassword);
        userService.createUser(user);
        String token = jwtService.generateToken(user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(token);
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody User user){
        User userfound = userService.getUserByUsername(user.getUserName());
        if(bCryptPasswordEncoder.matches(user.getPassword(),userfound.getPassword())){
            String token = jwtService.generateToken(userfound.getId());
            return ResponseEntity.status(HttpStatus.OK).body(token);
        }else{
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
