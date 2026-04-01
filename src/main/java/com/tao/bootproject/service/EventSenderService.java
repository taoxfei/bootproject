package com.tao.bootproject.service;

import com.tao.bootproject.event.HelloEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EventSenderService {

    private final ApplicationContext applicationContext;

    public EventSenderService(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    // 2. 加上 @Async 注解，该方法将在新线程中执行
    @Async
    public void sendHelloEvent() {
        // 打印当前线程名称，验证是否为新线程
        System.out.println(">>> [发送线程] 当前线程: " + Thread.currentThread().getName());
        
        System.out.println("=== 准备在新线程中发送事件 ===");
        
        // 模拟一点耗时操作，证明主线程没有阻塞
        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        HelloEvent event = new HelloEvent(this, "hello world (from async thread)");
        applicationContext.publishEvent(event);
        
        System.out.println("=== 事件发送完毕 (异步) ===");
    }
}