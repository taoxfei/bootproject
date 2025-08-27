package com.tao.bootproject;

import org.springframework.stereotype.Component;

@Component
public class TestClass implements TestInterface{
    @Override
    public String getFunCod() {
        return "hello world!";
    }
}
