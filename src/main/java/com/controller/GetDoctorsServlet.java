package com.controller;

/*值班医生控制层：
 *1.根据科室id、日期id、时段id、获取该科室该时段的值班医生列表
*/

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import java.io.IOException;
import java.util.List;

import com.entity.Doctor;
import com.service.DoctorService;

@WebServlet("/getDoctorsServlet")
public class GetDoctorsServlet extends HttpServlet {
    private DoctorService doctorService = new DoctorService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action=req.getParameter("action");
        if("loadDoctors".equals(action)){
            loadDoctors(req,resp);
        }
    }

    private void loadDoctors(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String departmentId=req.getParameter("departmentId");
        String date=req.getParameter("date");
        String time=req.getParameter("time");
        StringBuilder html = new StringBuilder();
        html.append("<option value=''>选择医生</option>");

        if(departmentId!=null&&!departmentId.trim().isEmpty()&&date!=null&&!date.trim().isEmpty()&&time!=null&&!time.trim().isEmpty()){
            //获取该科室该时段的值班医生列表
            List<Doctor> doctors=doctorService.findInSchedule(Integer.parseInt(departmentId),date,time);
            if(doctors != null){
                for(Doctor doctor : doctors){
                    System.out.println(doctor.getReal_name());
                    html.append("<option value='").append(doctor.getId()).append("'>");
                    html.append(doctor.getTitle()).append(" ").append(doctor.getReal_name());
                    html.append("</option>");
                }
            }
        }
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write(html.toString());
    }
}

