package com.its.controller;


import com.its.service.StudentService;
import com.its.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController {
    //使用@Resource注解注入UserService
    @Resource(name = "studentService")
    private StudentService studentService;
    public void getSchool() {
        this.studentService.getSchool();
        System.out.println("执行StudentController.getSchool()");
    }
}
