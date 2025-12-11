package com.entity;

//用户实体类

public class User {
    private int id; //用户id，自增
    private String username; //用户名
    private String password; //密码
    private String real_name; //真实姓名
    private String role; //身份：患者patient，医生doctor，药房人员pharmacist，管理员admin
    private String gender; //性别：male，female，other
    private int age; //年龄
    private String phone; //手机号

    public User() {
    }

    public User(String username, String password, String real_name, String role, String gender, int age, String phone) {
        this.username = username;
        this.password = password;
        this.real_name = real_name;
        this.role = role;
        this.gender = gender;
        this.age = age;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getReal_name() {
        return real_name;
    }

    public void setReal_name(String real_name) {
        this.real_name = real_name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}