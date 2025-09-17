package com.its.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("student")
@Scope("singleton")
public class Student {
    @Value("重师")
    private String school;

    public String getSchool() {return school;}
    public void setSchool(String school) {this.school = school;}

    public String toString() {return "school=" + school;}
}
