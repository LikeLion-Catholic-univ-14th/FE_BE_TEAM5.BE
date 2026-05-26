package com.example.setlog.post.controller;

import com.example.setlog.post.dto.UserRequestDTO;
import com.example.setlog.post.entity.User;
import com.example.setlog.post.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;

    @PostMapping
    public User createUser(
            @RequestBody UserRequestDTO dto) {

        User user = new User();
        user.setUsername(dto.getUsername());

        return userRepository.save(user);
    }
}
