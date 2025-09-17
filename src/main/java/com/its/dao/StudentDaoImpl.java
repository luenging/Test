package com.its.dao;

import com.its.entity.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Repository;

//使用@Repository注解将UserDaoImpl类标识为Spring中的Bean
@Repository("studentDao")
public class StudentDaoImpl implements StudentDao {
    public void getSchool(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Student student = (Student) applicationContext.getBean("student");
        System.out.println(student);
        System.out.println("执行StudentDaoImpl.getSchool()");
    }
}
