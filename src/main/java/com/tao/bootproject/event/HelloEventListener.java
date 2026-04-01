package com.tao.bootproject.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class HelloEventListener {

    // 监听 HelloEvent 类型的事件
    @EventListener
    public void handleHelloEvent(HelloEvent event) {
        System.out.println(">>> [监听器收到事件] 消息内容: " + event.getMessage());
        System.out.println(">>> [监听器收到事件] 事件源对象: " + event.getSource());
    }
}