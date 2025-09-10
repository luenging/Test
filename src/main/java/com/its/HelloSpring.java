package com.its;

public class HelloSpring {
    private String userName;
    public void show() {
        System.out.println(userName+":欢迎来到Spring");
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
}
