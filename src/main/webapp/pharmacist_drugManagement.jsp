<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.entity.Drug" %>
<%@ page import="java.util.List" %>

<%--医疗管理系统-药品管理--%>

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-药品管理</title>
    <link rel="stylesheet" href="css/pharmacist_drugManagement.css">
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
    <h1>药品管理</h1>

    <%-- 消息提示 --%>
    <% if (request.getAttribute("message") != null) {
        String message = request.getAttribute("message").toString();
    %>
    <div class="message"><%= message %></div>
    <% }
        if (request.getParameter("message") != null) {
            String message = request.getParameter("message");
    %>
    <div class="message"><%= message %></div>
    <% } %>

    <!-- 搜索框 -->
    <div class="search_container">
        <form action="drugManagementServlet" method="GET" class="search-form" autocapitalize="off" id="searchForm">
            <div class="search-row">
                <input type="hidden" name="action" value="search">

                <!-- 药品名称搜索 -->
                <div class="form-group">
                    <label for="name">药品名称:</label>
                    <input type="text" id="name" name="name" value="<%= request.getParameter("name") != null ? request.getParameter("name") : "" %>" placeholder="输入药品名称">
                </div>
                <!-- 搜索按钮 -->
                <button type="submit" class="search-btn">搜索</button>

                <!-- 添加药品按钮 -->
                <a href="drugManagementServlet?action=add" class="btn btn-primary">添加药品</a>
            </div>
        </form>
    </div>

    <!-- 加载所有药品信息 -->
    <%
        if (request.getAttribute("drugs") == null) {
            response.sendRedirect("drugManagementServlet?action=search");
            return;
        }
    %>

    <!-- 药品表单（添加/编辑）-->
    <% Drug editDrug = (Drug) request.getAttribute("drug");
        if (editDrug != null || "add".equals(request.getParameter("action"))) {%>
    <div class="form-container">
        <form action="drugManagementServlet" method="post">
            <input type="hidden" name="action" value="<%= editDrug != null ? "update" : "add" %>">
            <% if (editDrug != null) { %>
            <input type="hidden" name="id" value="<%= editDrug.getId() %>">
            <% } %>

            <div class="form-group">
                <label for="drugName">药品名称：</label>
                <input type="text" id="drugName" name="name" value="<%= editDrug != null ? editDrug.getName() : "" %>" required>
            </div>

            <div class="form-group">
                <label for="drugStock">库存数量：</label>
                <input type="number" id="drugStock" name="stock" value="<%= editDrug != null ? editDrug.getStock() : 0 %>" min="0" required>
            </div>

            <div class="form-group">
                <label for="drugPrice">药品价格：</label>
                <input type="number" id="drugPrice" name="price" step="0.01" value="<%= editDrug != null ? editDrug.getPrice() : 0 %>" min="0" required>
            </div>

            <button type="submit" class="btn btn-primary">
                <%= editDrug != null ? "更新药品" : "添加药品" %>
            </button>

            <a href="pharmacist_drugManagement.jsp" class="btn">取消</a>
        </form>
    </div>
    <% } %>

    <!-- 药品列表 -->
    <div class="table-container">
        <table class="data-table">
            <thead>
            <tr>
                <th>药品编号</th>
                <th>药品名称</th>
                <th>库存数量</th>
                <th>药品价格</th>
                <th>操作</th>
            </tr>
            </thead>
            <tbody>
            <% List<Drug> drugs = (List<Drug>) request.getAttribute("drugs");
                int index = 1;
                if (drugs != null && !drugs.isEmpty()) {
                    for (Drug drug : drugs) {
            %>
            <tr>
                <td><%= index++ %></td>
                <td><%= drug.getName() %></td>
                <td><%= drug.getStock() %></td>
                <td><%= drug.getPrice() %>元</td>
                <td>
                    <a href="drugManagementServlet?action=edit&id=<%= drug.getId() %>" class="action-btn btn-edit">编辑</a>
                    <a href="drugManagementServlet?action=delete&id=<%= drug.getId() %>" class="action-btn btn-delete" onclick="return confirm('确定要删除该药品吗？')">删除</a>
                </td>
            </tr>
            <% } } else { %>
            <tr>
                <td colspan="5" style="text-align: center; color: #999; padding: 30px;">暂无药品数据</td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>