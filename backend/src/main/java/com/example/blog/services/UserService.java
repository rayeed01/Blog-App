package com.example.blog.services;

import com.example.blog.domain.entity.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID id);
}
