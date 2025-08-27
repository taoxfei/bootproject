package com.tao.bootproject.controller;

import com.tao.bootproject.service.BatchProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/batch")
public class CacheOnceController {

    @Autowired
    private BatchProcessingService batchService;

    /**
     * 提交批处理任务
     */
    @GetMapping("/submit")
    public String submitBatch(
            @RequestParam String id,
            @RequestParam(defaultValue = "1") String filter) {

        CompletableFuture<Void> future = batchService.processBatch(id, filter);
        System.out.println("✅ 提交任务结束");
        return "📬 任务 [" + id + "] 已提交，正在处理...";
    }
}