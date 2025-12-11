package com.dto;

//用户数据传输对象

import com.entity.User;

public class UserDto {
    private String result;
    private User user; //用户信息

    public UserDto() {}

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
