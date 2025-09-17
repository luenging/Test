package com.its.service;

import com.its.dao.UserDao;
import com.its.dao.UserDaoImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

public class UserServiceImpl implements UserService{
    /*private UserDao  userDao = new UserDaoImpl();*/

    private UserDao userDao;

    public void getUser(){
        userDao.getUser();
    }
    public void setUserDao(UserDaoImpl userDao) {
        this.userDao = userDao;
    }
}
