package com.tao.bootproject.controller;

import com.tao.bootproject.service.CacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CacheController {
    @Autowired
    private CacheService cacheService;
    @RequestMapping("/getCacheData")
    public String getCacheData() {
        System.out.println("开始");
        return cacheService.getCacheData().toString();
    }

}
