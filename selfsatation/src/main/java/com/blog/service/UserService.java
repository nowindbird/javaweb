package com.blog.service;

import com.blog.entity.User;

public interface UserService {

    User getUserByUsername(String username);

    User getUserById(Long id);

    boolean updateUser(User user);
}
