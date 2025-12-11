package com.dao;

/*用户操作实现类
 * 1.创建用户
 * 2.通过用户名查询用户
 * 3.根据身份查找用户
 * 4.查找所有用户
 */

import com.entity.User;
import com.util.JDBCUtil;

import java.util.List;

public class UserDao{
    //创建用户
    public User createUser(User user){
        String sql="insert into user(username,password,real_name,role,gender,age,phone) values(?,?,?,?,?,?,?)";
        int row = JDBCUtil.executeUpdate(sql, user.getUsername(), user.getPassword(), user.getReal_name(), user.getRole(), user.getGender(), user.getAge(), user.getPhone());
        if(row>0) return user;
        return null;
    }

    //根据用户名查找用户
    public User findByUsername(String username){
        String sql="select * from user where username=?";
        List<User> users = JDBCUtil.executeQuery(sql, User.class, username);
        if(users.size()==0) return null;
        return users.get(0);
    }

    //根据用户身份查找用户
    public List<User> findByRole(String role){
        String sql="select * from user where role=?";
        return JDBCUtil.executeQuery(sql, User.class, role);
    }

    //查找所有用户
    public List<User> findAll(){
        String sql="select * from user";
        return JDBCUtil.executeQuery(sql, User.class);
    }
}
