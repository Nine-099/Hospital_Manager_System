package com.controller;

/*费用支付控制层
* 1.处理患者支付费用请求
 */

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import java.io.IOException;
import java.io.PrintWriter;

import com.service.AppointmentService;

@WebServlet("/payFeeServlet")
public class PayFeeServlet extends HttpServlet {
    private AppointmentService appointmentService = new AppointmentService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
            int appointmentId = Integer.parseInt(request.getParameter("appointmentId"));

            // 更新支付状态为已支付
            boolean result = appointmentService.updatePaymentStatus(appointmentId, "paid");

            if (result) {
                out.print("{\"success\": true, \"message\": \"支付成功\"}");
            } else {
                out.print("{\"success\": false, \"message\": \"支付失败\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"success\": false, \"message\": \"系统错误\"}");
        }
    }
}