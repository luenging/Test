package com.its.service;


import com.its.dao.StudentDao;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

//使用@Service注解将UserServiceImpl类标识为Spring中的Bean
@Service("studentService")
public class StudentSeviceImpl implements StudentService {
    //使用@Resource注解注入UserDao
    @Resource(name = "studentDao")
    private StudentDao studentDao;

    public void getSchool(){
        this.studentDao.getSchool();
        System.out.println("执行StudentServiceImpl.getSchool()");
    }
}
