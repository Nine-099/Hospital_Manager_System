<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.entity.Appointment"%>

<%--医疗管理系统-患者查询预约记录--%>

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-我的预约</title>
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
            <%
                com.entity.User user=(com.entity.User)session.getAttribute("user");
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
    <h1>我的预约</h1>

    <%--搜索区域--%>
    <div class="search_container">
        <form action="appointmentQueryServlet" method="POST" class="search-form" autocapitalize="off">
            <div class="search-row">
                <!-- 查询类型 -->
                <input type="hidden" name="type" value="patient">

                <!-- 患者id  -->
                <input type="hidden" name="patient_id" value="<%= user.getId() %>">

                <!--科室选择 -->
                <div class="form-group">
                    <label for="department">科室:</label>
                    <select id="department" name="department_id">
                        <option value="">全部科室</option>
                        <%
                            com.service.DepartmentService deptService = new com.service.DepartmentService();
                            List<com.entity.Department> departments = deptService.findAll();
                            String selectedDepartment = request.getParameter("department_id");
                            if(departments != null){
                                for(com.entity.Department department : departments){
                                    String selected = (selectedDepartment != null && selectedDepartment.equals(String.valueOf(department.getId()))) ? "selected" : "";
                        %>
                        <option value="<%= department.getId() %>" <%= selected %>><%= department.getName() %></option>
                        <%
                                }
                            }
                        %>
                    </select>
                </div>

                <!-- 状态选择 -->
                <div class="form-group">
                    <label for="status">状态:</label>
                    <select id="status" name="status">
                        <option value="">全部状态</option>
                        <%
                            String selectedStatus = request.getParameter("status");
                            String waitingSelected = ("waiting".equals(selectedStatus)) ? "selected" : "";
                            String doneSelected = ("done".equals(selectedStatus)) ? "selected" : "";
                            String canceledSelected = ("canceled".equals(selectedStatus)) ? "selected" : "";
                        %>
                        <option value="waiting" <%= waitingSelected%>>待处理</option>
                        <option value="done" <%= doneSelected %>>已完成</option>
                        <option value="canceled" <%= canceledSelected %>>已取消</option>
                    </select>
                </div>

                <!-- 支付状态选择 -->
                <div class="form-group">
                    <label for="pay_status">支付状态:</label>
                    <select id="pay_status" name="pay_status">
                        <option value="">全部</option>
                        <%
                          String selectedPayStatus = request.getParameter("pay_status");
                          String unpaidSelected = ("unpaid".equals(selectedPayStatus)) ? "selected" : "";
                          String paidSelected = ("paid".equals(selectedPayStatus)) ? "selected" : "";
                        %>
                        <option value="unpaid" <%= unpaidSelected %>>未支付</option>
                        <option value="paid" <%= paidSelected%>>已支付</option>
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
                <th>科室</th>
                <th>医生</th>
                <th>预约日期</th>
                <th>预约时间</th>
                <th>费用</th>
                <th>支付状态</th>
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
                <td><%= appointment.getDepartment_name() %></td>
                <td><%= appointment.getDoctor_name() %></td>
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
                <td><%= appointment.getFee() %>元</td>
                <td>
                    <span class="pay-status <%= "paid".equals(appointment.getPay_status()) ? "paid" : "unpaid" %>">
                        <%= "paid".equals(appointment.getPay_status()) ? "已支付" : "未支付" %>
                    </span>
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
                <td colspan="8" style="text-align: center;">暂无预约记录</td>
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
