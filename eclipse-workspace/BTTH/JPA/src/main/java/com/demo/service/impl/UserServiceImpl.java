package com.demo.service.impl;

import com.dao.impl.UserDaoImpl;
import com.demo.dao.IUserDao;
import com.demo.entity.User;
import com.demo.service.IUserService;

public class UserServiceImpl implements IUserService {

    IUserDao userDao = new UserDaoImpl();

    @Override
    public void insert(User user) {
        userDao.insert(user);
    }

    @Override
    public User findById(String username) {
        return userDao.findById(username);
    }
}
