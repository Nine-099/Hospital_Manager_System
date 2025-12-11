package com.controller;

/*创建预约挂号控制层
* 1.处理患者预约挂号请求（返回预约结果，添加预约记录到数据库）
*/

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import java.io.IOException;
import java.io.PrintWriter;

import com.service.AppointmentService;

@WebServlet("/appointmentCreateServlet")
public class AppointmentCreatServlet extends HttpServlet{
    private AppointmentService appointmentService = new AppointmentService();

    //处理患者预约挂号请求
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        try {
            int patientId = Integer.parseInt(req.getParameter("patientId"));
            int doctorId = Integer.parseInt(req.getParameter("doctorId"));
            int departmentId = Integer.parseInt(req.getParameter("departmentId"));
            String date = req.getParameter("date");
            String time = req.getParameter("time");
            boolean result = appointmentService.createAppointment(patientId, doctorId, departmentId, date, time);
            if(result){
                out.print("{\"success\": true, \"message\": \"预约成功！\"}");
            } else {
                out.print("{\"success\": false, \"message\": \"预约失败，请重试！\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"success\": false, \"message\": \"系统错误，请稍后重试\"}");
        }finally{
            out.close();
        }
    }
}
