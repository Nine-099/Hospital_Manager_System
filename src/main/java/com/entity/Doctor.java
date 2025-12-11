package com.entity;

//医生实体类

public class Doctor {
    private int id; //医生id，自增
    private int user_id; //医生用户id
    private String real_name; //医生真实姓名（数据表中没有）
    private int department_id; //医生科室id
    private String department_name; //科室名称（数据表中没有）
    private String title; //医生职称

    public Doctor() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getReal_name() {
        return real_name;
    }

    public void setReal_name(String real_name) {
        this.real_name = real_name;
    }

    public int getDepartment_id() {
        return department_id;
    }

    public String getDepartment_name() {
        return department_name;
    }

    public void setDepartment_name(String department_name) {
        this.department_name = department_name;
    }
    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
