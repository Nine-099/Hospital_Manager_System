package com.service;

/*用户服务类
 * 1.用户登录
 * 2.用户注册
 * 3.根据身份查找用户
 * 4.查找所有用户
 */

import com.dto.UserDto;
import com.dao.UserDao;
import com.entity.User;

import java.util.List;

public class UserService{
    private UserDao userDao=new UserDao();

    //用户登录
    public UserDto login(String username, String password) {
        UserDto userDto=new UserDto();
        //1.通过username查询数据库
        User user=userDao.findByUsername(username);
        //2.查询结果为空，username错误
        if(user==null){
            System.out.println("用户不存在");
            userDto.setResult("用户不存在");
            userDto.setUser(null);
        }
        //3.查询结果不为空，判断password是否正确
        else if(!user.getPassword().equals(password)){
            userDto.setResult("密码错误");
            userDto.setUser(null);
        }
        //4.返回结果
        else{
            userDto.setResult("登录成功");
            userDto.setUser(user);
        }
        return userDto;
    }

    //用户注册
    public UserDto register(String username, String real_name, String password, String gender, String age, String phone){
        UserDto userDto=new UserDto();
        UserDao userDao=new UserDao();
        User user = new User(username, password, real_name, "patient", gender, Integer.parseInt(age), phone);
        userDto.setUser(userDao.createUser(user));
        if(userDto.getUser()!=null){
            userDto.setResult("注册成功");
        }else{
            userDto.setResult("注册失败");
        }
        return userDto;
    }

    //根据身份查找用户
    public List<User> findByRole(String role){
        return userDao.findByRole(role);
    }

    //查找所有用户
    public List<User> findAll(){
        return userDao.findAll();
    }
}
