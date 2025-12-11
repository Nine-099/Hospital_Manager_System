package com.controller;

/*值班日期控制层
 *1.根据科室id获取日期列表
 */

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import java.io.IOException;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

import com.entity.Schedule;
import com.service.ScheduleService;

@WebServlet("/getDatesServlet")
public class GetDatesServlet extends HttpServlet {
    private ScheduleService scheduleService = new ScheduleService();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action=req.getParameter("action");
        if("loadDates".equals(action)){
            loadDates(req,resp);
        }
    }

    private void loadDates(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String departmentId=req.getParameter("departmentId");
        StringBuilder html = new StringBuilder();
        html.append("<option value=''>选择日期</option>");

        if(departmentId!=null&&!departmentId.trim().isEmpty()){
            List<Schedule> schedules=scheduleService.findScheduleByDepartmentId(Integer.parseInt(departmentId));
            if(schedules != null){
                Set<String> dates = new HashSet<>();
                for(Schedule schedule : schedules){
                    dates.add(schedule.getDuty_date());
                }
                for(String date : dates){
                    html.append("<option value='").append(date).append("'>");
                    html.append(date);
                    html.append("</option>");
                }
            }
        }
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write(html.toString());
    }
}

