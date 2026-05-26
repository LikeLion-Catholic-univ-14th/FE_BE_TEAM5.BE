package com.example.setlog.post.repository;

import com.example.setlog.post.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
        extends JpaRepository<User, Long> {
}
