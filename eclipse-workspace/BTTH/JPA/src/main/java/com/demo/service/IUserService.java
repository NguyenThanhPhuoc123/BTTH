package com.demo.service;

import com.demo.entity.User;

public interface IUserService {
    void insert(User user);
    User findById(String username);
}
