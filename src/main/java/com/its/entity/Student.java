package com.its.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("Student")
public class Student {
    /*public String class_no = "三班";*/
    /*@Value("一班")//无set方法*/
    public  String class_no;

    @Value("一班")//有set方法
    public void setClass_no(String class_no) {
        this.class_no = class_no;
    }
}
