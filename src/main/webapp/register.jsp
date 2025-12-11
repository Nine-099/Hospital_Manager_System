<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>

<!-- 医疗管理系统-注册 -->

<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>医疗管理系统-注册</title>
  <link rel="stylesheet" href="css/register.css">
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
  <div class="register-box">
    <h2 class="register-title">用户注册</h2>

    <!-- 注册表单 -->
    <form action="registerServlet" method="POST">
      <!-- 用户名输入框 -->
      <div class="form-group">
        <label class="form-label">用户名</label>
        <input type="text" id="username" name="username" class="form-input" placeholder="请输入用户名" required>
      </div>

      <!-- 真实姓名输入框 -->
      <div class="form-group">
        <label class="form-label">真实姓名</label>
        <input type="text" id="real_name" name="real_name" class="form-input" placeholder="请输入真实姓名" required>
      </div>

      <!-- 密码输入框 -->
      <div class="form-group">
        <label class="form-label">密码</label>
        <input type="password" id="password" name="password" class="form-input" placeholder="请输入密码" required>
      </div>

      <!-- 密码确认输入框 -->
      <div class="form-group">
        <label class="form-label">确认密码</label>
        <input type="password" id="password_confirm" name="password_confirm" class="form-input" placeholder="请再次输入密码" required>
      </div>

      <!-- 性别输入框 -->
      <div class="form-group">
        <label class="form-label">性别</label>
        <input type="text" id="gender" name="gender" class="form-input" placeholder="请输入性别（m/fm）" required>
      </div>

      <!-- 年龄输入框 -->
      <div class="form-group">
        <label class="form-label">年龄</label>
        <input type="text" id="age" name="age" class="form-input" placeholder="请输入年龄" required>
      </div>

      <!-- 联系方式输入框 -->
      <div class="form-group">
        <label class="form-label">联系方式</label>
        <input type="text" id="phone" name="phone" class="form-input" placeholder="请输入联系方式" required>
      </div>

      <%-- 错误提示信息显示 --%>
      <span class="form-msg" id="errorMsg">
        <%
          String passwordError = (String) request.getAttribute("passwordError");
          if(passwordError != null) out.print(passwordError);
          String genderError = (String) request.getAttribute("genderError");
          if(genderError != null) out.print(genderError);
          String registerError = (String) request.getAttribute("registerError");
          if(registerError != null) out.print(registerError);
          String registerSuccess = (String) request.getAttribute("registerSuccess");
          if(registerSuccess != null) out.print(registerSuccess);
        %>
      </span>

      <!-- 注册按钮 -->
      <button type="submit" class="register-btn">注册</button>

      <!-- 返回按钮 -->
      <button type="button" class="back-btn" onclick="window.location.href='index.jsp'">返回</button>
    </form>
  </div>
</div>
</body>
</html>