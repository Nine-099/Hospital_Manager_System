<%@ page contentType="text/html;charset=UTF-8" %>

<!--医疗管理系统-用户端-实时通信-->

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>医疗管理系统-用户端-实时通信</title>
    <link rel="stylesheet" href="css/communication.css">
</head>

<body>
<div class="chat-container">
    <div class="chat-header">患者端 - 实时通信</div>
    <!-- 聊天内容展示区 -->
    <div id="chat-box" class="chat-box"></div>
    <div class="input-container">
        <input type="text" id="message" class="message-input" placeholder="请输入消息..." />
        <button class="send-btn" onclick="sendMessage()">发送</button>
    </div>
</div>

<script>
    let socket;
    // 建立WebSocket连接
    function connect() {
        socket = new WebSocket("ws://localhost:8080/demo_war_exploded/socket");
        socket.onmessage = function(event) {
            let message = event.data;
            displayMessage("医生", message, "doctor");
        };
    }

    //发送消息
    function sendMessage() {
        let message = document.getElementById("message").value;
        if (message.trim() !== "") {
            socket.send(message);
            displayMessage("患者", message, "patient");
        }
        document.getElementById("message").value = ""; // 清空输入框
    }

    //显示消息
    function displayMessage(sender, message, type) {
        let chatBox = document.getElementById("chat-box");
        let messageElement = document.createElement("div");
        messageElement.classList.add("message");
        messageElement.classList.add(type + "-message");
        messageElement.innerHTML = "<strong>" + sender + ":</strong> " + message;
        chatBox.appendChild(messageElement);
        chatBox.scrollTop = chatBox.scrollHeight; // 滚动到最底部
    }

    //页面加载时自动连接WebSocket
    window.onload = connect;
</script>
</body>
</html>
