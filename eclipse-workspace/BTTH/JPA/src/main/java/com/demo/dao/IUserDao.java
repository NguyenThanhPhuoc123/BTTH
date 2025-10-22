package com.demo.dao;

import com.demo.entity.User;

public interface IUserDao {
    void insert(User user);
    User findById(String username);
}
