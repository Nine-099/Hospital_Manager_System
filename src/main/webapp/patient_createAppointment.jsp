<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>

<%--医疗管理系统-患者预约挂号--%>

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-预约挂号</title>
    <link rel="stylesheet" href="css/patient_createAppointment.css">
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
                com.entity.User user = (com.entity.User) session.getAttribute("user");
                if (user == null) {
                    response.sendRedirect("index.jsp");
                    return;
                }
            %>
            <span class="user-name"><%= user.getReal_name() %></span>
        </div>
    </div>
</div>

<!-- 主体内容区域 -->
<div class="main-container">
    <h1>预约挂号</h1>

    <form action="appointmentCreateServlet" method="POST">
        <!-- 患者信息 -->
        <input type="hidden" name="patientId" value="<%=user.getId()%>">

        <!-- 科室选择 -->
        <div class="form-group">
            <label for="department">选择科室：</label>
            <select id="department" name="departmentId" onchange="loadDates()" required>
                <option value="">选择科室</option>
                <%
                    com.service.DepartmentService deptService = new com.service.DepartmentService();
                    List<com.entity.Department> departments = deptService.findAll();
                    if(departments != null){
                        for(com.entity.Department department : departments){
                %>
                <option value="<%= department.getId() %>"><%= department.getName() %></option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <!-- 日期选择  -->
        <div class = "form-group">
            <label for="date">选择日期：</label>
            <select id="date" name="date" required>
                <option value="">请选择日期</option>
            </select>
        </div>

        <!-- 时段选择 -->
        <div class = "form-group">
            <label for="time">选择时段：</label>
            <select id="time" name="time" onclick="loadDoctors()" required>
                <option value="">请先选择日期</option>
                <option value="morning">上午</option>
                <option value="afternoon">下午</option>
                <option value="evening">晚上</option>
            </select>
        </div>

        <!-- 医生选择 -->
        <div class="form-group">
            <label for="doctor">选择医生：</label>
            <select id="doctor" name="doctorId" required>
                <option value="">请先选择科室、日期和时段</option>
            </select>
        </div>

        <!-- 提交按钮 -->
        <div class="form-group">
            <button type="button" onclick="handleFormSubmit()">提交预约</button>
        </div>
    </form>
</div>

<script>
    //加载日期选项
    function loadDates() {
        const departmentId = document.getElementById("department").value;
        const dateSelect = document.getElementById("date");
        const timeSelect = document.getElementById("time");
        const doctorSelect = document.getElementById("doctor");
        if(departmentId === "") {
            dateSelect.innerHTML = "<option value=''>请选择日期</option>";
            timeSelect.innerHTML = "<option value=''>请先选择日期</option>";
            doctorSelect.innerHTML = "<option value=''>请先选择科室、日期和时段</option>";
            return;
        }
        //发送 AJAX 请求获取该科室的值班日期
        fetch("${pageContext.request.contextPath}/getDatesServlet?action=loadDates&departmentId=" + departmentId)
            .then(response => response.text())
            .then(htmlData => {
                dateSelect.innerHTML = htmlData;
            })
            .catch(error => console.error('Error:', error));
    }

    //加载医生
    function loadDoctors() {
        const departmentId = document.getElementById("department").value;
        const date = document.getElementById("date").value;
        const time = document.getElementById("time").value;
        const doctorSelect = document.getElementById("doctor");
        if(departmentId === "" || date === "" || time === "") {
            doctorSelect.innerHTML = "<option value=''>请先选择科室、日期和时段</option>";
            return;
        }
        //发送 AJAX 请求获取符合条件的医生
        fetch("${pageContext.request.contextPath}/getDoctorsServlet?action=loadDoctors&departmentId=" +
            departmentId + "&date=" + date + "&time=" + time)
            .then(response => response.text())
            .then(htmlData => {
                doctorSelect.innerHTML = htmlData;
            })
            .catch(error => console.error('Error:', error));
    }

    // 处理表单提交
    function handleFormSubmit() {
        const patientId = document.querySelector("input[name='patientId']").value;
        const doctorId = document.getElementById("doctor").value;
        const departmentId = document.getElementById("department").value;
        const date = document.getElementById("date").value;
        const time = document.getElementById("time").value;
        if(patientId === "" || doctorId === "" || departmentId === "" || date === "" || time === "") {
            alert("请填写完整的预约信息！");
            return;
        }
        fetch("${pageContext.request.contextPath}/appointmentCreateServlet", {
            method: "POST",
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            },
            body: 'patientId=' + patientId +
                '&doctorId=' + doctorId +
                '&departmentId=' + departmentId +
                '&date=' + date +
                '&time=' + time
        })
            .then(response => response.json())
            .then(data => {
                if(data.success) {
                    alert("预约成功！请及时支付预约费用！");
                    window.location.href = "${pageContext.request.contextPath}/patient_home.jsp";
                } else {
                    alert("预约失败：" + data.message);
                }
            })
            .catch(error => {
                console.error('Error:', error);
                alert("请求错误，请稍后重试！");
            });
    }
</script>
</body>
</html>
