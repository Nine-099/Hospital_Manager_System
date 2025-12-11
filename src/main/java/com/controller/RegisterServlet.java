package com.controller;

/*注册验证控制层
 * 1.注册验证
 */

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import java.io.IOException;

import com.service.UserService;
import com.entity.User;
import com.dto.UserDto;

@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet{
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String real_name = req.getParameter("real_name");
        String password = req.getParameter("password");
        String password_confirm = req.getParameter("password_confirm");

        //验证密码
        if(!password.equals(password_confirm)) {
            req.setAttribute("passwordError", "两次密码不一致");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }
        String gender = req.getParameter("gender");

        //验证性别
        if(gender.equals("m"))
            gender="male";
        else if(gender.equals("fm"))
            gender="female";
        else {
            req.setAttribute("genderError", "性别格式错误");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        String age = req.getParameter("age");
        String phone = req.getParameter("phone");

        //输出
        System.out.println("*注册：*");
        System.out.println("用户名：" + username);
        System.out.println("真实姓名：" + real_name);
        System.out.println("密码：" + password);
        System.out.println("性别：" + gender);
        System.out.println("年龄：" + age);
        System.out.println("手机号：" + phone);


        //进行注册验证
        String result="";
        UserService userService = new UserService();
        UserDto userDto;
        userDto=userService.register(username, real_name, password, gender, age, phone);
        result=userDto.getResult();

        switch(result){
            case "密码不一致":
                req.setAttribute("passwordError", "密码不一致");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                break;
            case "注册失败":
                req.setAttribute("registerError", "注册失败，请重试！");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                break;
            case "注册成功":
                req.getSession().setAttribute("registerSuccess", "注册成功");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                break;
        }

    }
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("register.jsp");
    }
}