package com.dao.impl;

import com.demo.dao.IUserDao;
import com.demo.entity.User;

public class UserDaoImpl extends AbstractEntityDao<User> implements IUserDao {
    public UserDaoImpl() {
        super(User.class);
    }

    
    @Override
    public User findById(String username) {
        return super.findById(username);
    }
}

