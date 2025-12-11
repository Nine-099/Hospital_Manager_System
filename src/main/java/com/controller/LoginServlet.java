package com.controller;

/*登录验证控制层
 * 1.登录验证
 */

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import java.io.IOException;

import com.service.UserService;
import com.dto.UserDto;

@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet{
    private UserService userService=new UserService();

    //处理post请求（登录表单提交）
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username"); //获取登录的用户名
        String password = req.getParameter("password"); //获取登录的密码

        //输出
        System.out.println("*登录：*");
        System.out.println("用户名：" + username);
        System.out.println("密码：" + password);

        //进行登录验证
        UserDto userDto=userService.login(username, password);
        switch(userDto.getResult()){
            case "用户不存在":  //用户不存在
                req.setAttribute("usernameError", "用户不存在");
                req.getRequestDispatcher("/index.jsp").forward(req, resp);
                break;
            case "密码错误":  //密码错误
                req.setAttribute("passwordError", "密码错误");
                req.getRequestDispatcher("/index.jsp").forward(req, resp);
                break;
            case "登录成功":  //登录成功
                req.getSession().setAttribute("user", userDto.getUser());
                //根据用户类型跳转到对应主页
                switch(userDto.getUser().getRole()){
                    case "patient":
                        resp.sendRedirect("patient_home.jsp");
                        break;
                    case "doctor":
                        resp.sendRedirect("doctor_home.jsp");
                        break;
                    case "pharmacist":
                        resp.sendRedirect("pharmacist_home.jsp");
                        break;
                }
                break;
        }
    }

    //处理Get请求
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("index.jsp");
    }
}