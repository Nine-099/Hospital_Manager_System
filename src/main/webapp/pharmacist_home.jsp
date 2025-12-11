<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>

<%--医疗管理系统-药房管理人员主页--%>

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-药房管理人员主页</title>
    <link rel="stylesheet" href="css/pharmacist_home.css">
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
            <img src="img/用户头像.jpg" alt="药房管理人员头像" class="user-avatar">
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
    <div class="welcome-section">
        <h2 class="welcome-title">您好，<%=user.getReal_name()%></h2>
        <p class="welcome-subtitle">今天是<span id="current-date">
            <%= new SimpleDateFormat("yyyy年MM月dd日").format(new Date())%>
        </p>
    </div>

    <div class="function-grid">
        <!-- 药品管理 -->
        <div class="function-card">
            <h3 class="card-title">药品管理</h3>
            <p class="card-desc">对现有药品进行管理，包括价格、库存调整等。</p>
            <a href="pharmacist_drugManagement.jsp" class="card-link">管理药品</a>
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
    //实时更新日期时间
    function updateDateTime() {
        const now = new Date();
        const options = {
            year: 'numeric',
            month: 'long',
            day: 'numeric'
        };
        document.getElementById('current-date').textContent = now.toLocaleDateString('zh-CN', options);
    }
    //页面加载后立即更新日期
    updateDateTime();
</script>
</body>
</html>
