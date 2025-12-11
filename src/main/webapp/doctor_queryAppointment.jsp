<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>

<%@ page import="com.entity.Appointment"%>
<%@ page import="java.util.Set" %>
<%@ page import="java.util.HashSet" %>

<%--医疗管理系统-医生查询预约记录--%>

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-当前预约</title>
    <link rel="stylesheet" href="css/queryAppointment.css">
</head>
<body>

<!-- 顶部导航栏 -->
<div class="header">
    <div class="header-left">
        <div class="header-logo">
            <img src="img/医疗管理系统图标.jpg" alt="医疗管理系统图标">
        </div>
        <div class="header-title">医疗管理系统</div>
    </div>
    <div class="header-right">
        <div class="user-info">
            <img src="img/用户头像.jpg" alt="用户头像" class="user-avatar">
            <%com.entity.User user=(com.entity.User)session.getAttribute("user");
                if(user==null){
                    response.sendRedirect("index.jsp");
                    return;
                }
            %>
            <span class="user-name"><%=user.getReal_name()%></span>
        </div>
    </div>
</div>

<!-- 主体内容区域 -->
<div class="main-container">
    <h1>当前预约</h1>

    <%--搜索区域--%>
    <div class="search_container">
        <form action="appointmentQueryServlet" method="POST" class="search-form" autocapitalize="off">
            <div class="search-row">
                <!-- 查询类型 -->
                <input type="hidden" name="type" value="doctor">

                <!-- 支付状态 -->
                <input type="hidden" name="pay_status" valur="paid">

                <!-- 医生id  -->
                <input type="hidden" name="doctor_id" value="<%= user.getId() %>">

                <!--患者选择 -->
                <div class="form-group">
                    <label for="patient">患者:</label>
                    <select id="patient" name="patient_id">
                        <option value="">全部患者</option>
                        <%
                            com.service.UserService patientService = new com.service.UserService();
                            List<com.entity.User> patients = patientService.findByRole("patient");
                            String selectedPatient = request.getParameter("patient_id");
                            if(patients != null){
                                for(com.entity.User patient : patients){
                                    String selected = (selectedPatient != null && selectedPatient.equals(String.valueOf(patient.getId()))) ? "selected" : "";
                        %>
                        <option value="<%= patient.getId() %>" <%= selected %>><%= patient.getReal_name() %></option>
                        <%
                                }
                            }
                        %>
                    </select>
                </div>

                <!-- 预约日期选择 -->
                <div class="form-group">
                    <label for="date">预约日期:</label>
                    <select id="date" name="date">
                        <option value="">全部日期</option>
                        <%
                            com.service.ScheduleService scheduleService = new com.service.ScheduleService();
                            List<com.entity.Schedule> schedules = scheduleService.findAll();
                            String selectedDate = request.getParameter("date");
                            if(schedules != null){
                                Set<String> dates = new HashSet<>();
                                for(com.entity.Schedule schedule : schedules) {
                                    dates.add(schedule.getDuty_date());
                                }
                                for(String date : dates){
                                    String selected = (selectedDate != null && selectedDate.equals(date)) ? "selected" : "";
                        %>
                        <option value="<%= date %>" <%= selected %>><%= date %></option>
                        <%
                                }
                            }
                        %>
                    </select>
                </div>

                <!-- 预约时段选择 -->
                <div class="form-group">
                    <label for="time">预约时段:</label>
                    <select id="time" name="time">
                        <option value="">全部时段</option>
                        <%
                            String selectedTime = request.getParameter("time");
                            String morningSelected = ("morning".equals(selectedTime)) ? "selected" : "";
                            String afternoonSelected = ("afternoon".equals(selectedTime)) ? "selected" : "";
                            String eveningSelected = ("evening".equals(selectedTime)) ? "selected" : "";
                        %>
                        <option value="morning" <%= morningSelected %>>上午</option>
                        <option value="afternoon" <%= afternoonSelected %>>下午</option>
                        <option value="evening" <%= eveningSelected %>>晚上</option>
                    </select>
                </div>

                <!-- 搜索按钮 -->
                <button type="submit" class="search-btn">搜索</button>
            </div>
        </form>
    </div>

    <!-- 预约记录表格 -->
    <div class="table-container">
        <table class="data-table">

            <!-- 表头 -->
            <thead>
            <tr>
                <th>预约编号</th>
                <th>患者</th>
                <th>预约日期</th>
                <th>预约时间</th>
                <th>预约状态</th>
            </tr>
            </thead>

            <!-- 数据行 -->
            <tbody id="appointmentTableBody">
            <%
                List<Appointment> appointments = (List<Appointment>) request.getAttribute("appointments");
                if (appointments != null && !appointments.isEmpty()) {
                    int index = 1;
                    for (Appointment appointment : appointments){
            %>
            <tr>
                <td><%= index++ %></td>
                <td><%= appointment.getPatient_name() %></td>
                <td><%= appointment.getAppointment_date() %></td>
                <td>
                    <%
                        String timeslot = appointment.getTime_slot();
                        if("morning".equals(timeslot)) out.print("上午");
                        else if("afternoon".equals(timeslot)) out.print("下午");
                        else if("evening".equals(timeslot)) out.print("晚上");
                        else out.print(" " + timeslot);
                    %>
                </td>
                <td>
                    <span class="status <%= appointment.getStatus() %>">
                        <%
                            String status = appointment.getStatus();
                            if (status.equals("waiting")) out.print("待处理");
                            else if (status.equals("done")) out.print("已完成");
                            else if (status.equals("canceled")) out.print("已取消");
                            else out.print(status);
                        %>
                    </span>
                </td>
            </tr>

            <!-- 无预约记录 -->
            <%
                }
            } else {
            %>
            <tr>
                <td colspan="5" style="text-align: center;">暂无预约记录</td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
