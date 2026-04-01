package com.tao.bootproject.event;

import org.springframework.context.ApplicationEvent;

// 自定义事件，继承 ApplicationEvent
public class HelloEvent extends ApplicationEvent {

    private final String message;

    /**
     * Create a new ApplicationEvent.
     *
     * @param source the object on which the event initially occurred (never null)
     * @param message 要传递的消息内容
     */
    public HelloEvent(Object source, String message) {
        super(source);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}