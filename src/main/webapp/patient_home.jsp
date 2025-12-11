<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>

<%--医疗管理系统-用户主页--%>

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-用户主页</title>
    <link rel="stylesheet" href="css/patient_home.css">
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
    <!-- 欢迎信息 -->
    <div class="welcome-section">
        <h1 class="welcome-title">您好，<%=user.getReal_name()%></h1>
        <p class="welcome-subtitle">今天是
            <span id="current-date">
                <%=new SimpleDateFormat("yyyy年MM月dd日").format(new Date())%>
            </span>，祝您身体健康！
        </p>
    </div>

    <!-- 功能列表 -->
    <div class="function-grid">
        <!-- 预约挂号 -->
        <div class="function-card">
            <div class="card-icon">
                <img src="img/patient/预约挂号.jpg" alt="预约挂号">
            </div>
            <h3 class="card-title">预约挂号</h3>
            <p class="card-desc">在线预约医生门诊，选择合适的时间就诊</p>
            <a href="patient_createAppointment.jsp" class="card-link">立即预约</a>
        </div>

        <!-- 挂号记录 -->
        <div class="function-card">
            <div class="card-icon">
                <img src="img/patient/挂号记录.jpg" alt="挂号记录">
            </div>
            <h3 class="card-title">挂号记录</h3>
            <p class="card-desc">查看您的历史挂号信息和就诊状态</p>
            <a href="patient_queryAppointment.jsp" class="card-link">查看记录</a>
        </div>

        <!-- 缴费页面 -->
        <div class="function-card">
            <div class="card-icon">
                <img src="img/patient/在线缴费.jpg" alt="在线缴费">
            </div>
            <h3 class="card-title">在线缴费</h3>
            <p class="card-desc">支付医疗费用，支持多种支付方式</p>
            <a href="patient_payFee.jsp" class="card-link">立即缴费</a>
        </div>

        <!-- 在线问医 -->
        <div class="function-card">
            <div class="card-icon">
                <img src="img/patient/在线问医.jpg" alt="在线问医">
            </div>
            <h3 class="card-title">在线问医</h3>
            <p class="card-desc">在线咨询医生，获取专业医疗建议</p>
            <a href="patient_communication.jsp" class="card-link">开始咨询</a>
        </div>

        <!-- 退出登录 -->
        <div class="function-card">
            <h3 class="card-title">退出当前账号</h3>
            <p class="card-desc"></p>
            <a href="index.jsp" class="card-link" style="background-color:rgba(216, 27, 27, 0.893);">退出登录</a>
        </div>
    </div>

    <!-- 底部信息 -->
    <div class="footer-info">
        <p>如有任何问题，请联系客服热线：<a href="#">400-123-4567</a></p>
    </div>
</div>

<script>
    // 实时更新日期时间
    function updateDateTime() {
        const now = new Date();
        const options = {
            year: 'numeric',
            month: 'long',
            day: 'numeric'
        };
        document.getElementById('current-date').textContent = now.toLocaleDateString('zh-CN', options);
    }
    // 页面加载后立即更新日期
    updateDateTime();
</script>
</body>
</html>
