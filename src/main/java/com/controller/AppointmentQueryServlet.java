package com.controller;

/*查询预约挂号控制层
 * 1.患者查询预约挂号记录（科室、状态、支付状态）
 * 2.医生查询预约挂号记录（患者、预约日期、预约时段）
 */

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import java.io.IOException;
import java.util.List;

import com.entity.Appointment;
import com.service.AppointmentService;


@WebServlet("/appointmentQueryServlet")
public class AppointmentQueryServlet extends HttpServlet{
    private AppointmentService appointmentService = new AppointmentService();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String queryType = req.getParameter("type");
        String patientIdStr = req.getParameter("patient_id");
        String doctorIdStr = req.getParameter("doctor_id");
        String departmentIdStr = req.getParameter("department_id");
        String date = req.getParameter("date");
        String time = req.getParameter("time");
        String status = req.getParameter("status");
        String payStatus = req.getParameter("pay_status");
        List<Appointment> appointments = null;

        int patientId = -1;
        int doctorId = -1;
        int departmentId = -1;
        if(patientIdStr != null && !patientIdStr.isEmpty()){
            patientId = Integer.parseInt(patientIdStr);
        }
        if(doctorIdStr != null && !doctorIdStr.isEmpty()){
            doctorId = Integer.parseInt(doctorIdStr);
        }
        if(departmentIdStr != null && !departmentIdStr.isEmpty()){
            departmentId = Integer.parseInt(departmentIdStr);
        }

        //患者查询预约挂号记录（科室、状态、支付状态）
        if("patient".equals(queryType) && patientIdStr != null && !patientIdStr.isEmpty()){
            appointments = appointmentService.patientQueryAppointments(patientId, departmentId, status, payStatus);
            req.setAttribute("appointments", appointments);
            req.getRequestDispatcher("patient_queryAppointment.jsp").forward(req, resp);
        }
        //医生查询预约挂号记录（患者、预约日期、预约时段）
        else if("doctor".equals(queryType)){
            appointments = appointmentService.doctorQueryAppointments(doctorId, patientId, date, time);
            req.setAttribute("appointments", appointments);
            req.getRequestDispatcher("doctor_queryAppointment.jsp").forward(req, resp);
        }
    }
}
