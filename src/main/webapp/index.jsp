<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>

<!-- 医疗管理系统-登录 -->

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-登录</title>
    <link rel="stylesheet" href="css/login.css">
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
</div>

<!-- 主体内容区域 -->
<div class="main-container">
    <div class="login-box">
        <h2 class="login-title">用户登录</h2>

        <!-- 登录表单 -->
        <form action="loginServlet" method="POST">
            <!-- 用户名输入框 -->
            <div class="form-group">
                <label class="form-label">用户名</label>
                <input type="text" id="username" name="username" class="form-input" placeholder="请输入用户名" required>
            </div>

            <!-- 密码输入框 -->
            <div class="form-group">
                <label class="form-label">密码</label>
                <input type="password" id="password" name="password" class="form-input" placeholder="请输入密码" required>
            </div>

            <%-- 错误提示信息显示 --%>
            <span class="form-msg" id="errorMsg">
                <%
                    String usernameError = (String) request.getAttribute("usernameError");
                    if(usernameError != null) out.print(usernameError);
                    String passwordError = (String) request.getAttribute("passwordError");
                    if(passwordError != null) out.print(passwordError);
                %>
            </span>

            <!-- 登录按钮 -->
            <button type="submit" class="login-btn">登录</button>

            <!-- 底部链接 -->
            <div class="login-links">
                <a href="register.jsp">注册新账号</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>