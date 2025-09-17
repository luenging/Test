package com.its.dao;

import com.its.entity.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Repository;
public class UserDaoImpl implements UserDao{
    public void getUser(){
        System.out.println("操作数据库，获取用户数据");
    }
}
