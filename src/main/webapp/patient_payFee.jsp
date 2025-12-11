<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>

<%--医疗管理系统-患者缴费--%>

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-缴费</title>
    <link rel="stylesheet" href="css/common.css">
    <link rel="stylesheet" href="css/patient_payFee.css">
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
    <h1 class="page-title">在线缴费</h1>

    <div class="fee-section">
        <!-- 待缴费项目 -->
        <h2 class="section-title">待缴费项目</h2>
        <%
            com.service.AppointmentService appointmentService = new com.service.AppointmentService();
            List<com.entity.Appointment> unpaidAppointments = appointmentService.findUnpaidAppointmentsByPatient(user.getId());
            if(unpaidAppointments != null && !unpaidAppointments.isEmpty()){
                for(com.entity.Appointment appointment : unpaidAppointments){
        %>

        <div class="fee-item">
            <!-- 费用信息 -->
            <div class="fee-info">
                <div class="fee-detail">
                    <h3>门诊挂号费</h3>
                    <p>医生：<%= appointment.getDoctor_name() %></p>
                    <p>科室：<%= appointment.getDepartment_name() %></p>
                    <p>费用：<span class="amount">¥<%= String.format("%.2f", appointment.getFee()) %></span></p>
                </div>
            </div>

            <!-- 支付按钮 -->
            <div class="fee-action">
                <button class="pay-btn" onclick="payFee(<%= appointment.getId() %>)">立即支付</button>
            </div>
        </div>

        <%
            }
        } else {
        %>
        <div class="no-data">
            <p>暂无待缴费项目</p>
        </div>
        <%
            }
        %>
    </div>
</div>

<script>
    function payFee(appointmentId) {
        if(confirm('确定要支付该费用吗？')) {
            //发送支付请求
            fetch('${pageContext.request.contextPath}/payFeeServlet', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded',
                },
                body: 'appointmentId=' + appointmentId
            })
                .then(response => response.json())
                .then(data => {
                    if (data.success) {
                        alert('支付成功！');
                        location.reload(); //刷新页面
                    } else {
                        alert('支付失败：' + data.message);
                    }
                })
                .catch(error => {
                    console.error('Error:', error);
                    alert('支付请求失败，请稍后重试');
                });
        }
    }
</script>
</body>
</html>