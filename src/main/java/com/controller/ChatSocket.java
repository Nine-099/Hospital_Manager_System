package com.controller;

import javax.websocket.*;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

@ServerEndpoint("/socket")
public class ChatSocket {
    // 用来存储当前在线的用户连接
    private static Set<Session> sessions = new HashSet<>();

    // 连接建立时触发
    @OnOpen
    public void onOpen(Session session) {
        sessions.add(session);
        System.out.println("连接已建立，当前连接数：" + sessions.size());
    }

    // 连接关闭时触发
    @OnClose
    public void onClose(Session session) {
        sessions.remove(session);
        System.out.println("连接已关闭，当前连接数：" + sessions.size());
    }

    // 接收到消息时触发
    @OnMessage
    public void onMessage(String message, Session session) throws IOException {
        System.out.println("收到消息: " + message);
        // 将消息发送给所有连接的客户端
        for (Session s : sessions) {
            if (s != session)
                s.getBasicRemote().sendText(message);
        }
    }

    // 发生错误时触发
    @OnError
    public void onError(Session session, Throwable throwable) {
        throwable.printStackTrace();
    }
}
