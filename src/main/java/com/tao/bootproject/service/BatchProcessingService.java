package com.tao.bootproject.service;

import com.tao.bootproject.dao.entity.Student;
import com.tao.bootproject.util.LocalTableCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class BatchProcessingService {
    @Autowired
    private DataSource dataSource;
    /**
     * 异步执行批处理任务
     */
    @Async
    public CompletableFuture<Void> processBatch(String taskId, String filterValue) {
        System.out.println("🧵 任务 [" + taskId + "] 开始执行，线程: " + Thread.currentThread().getName());

        // ✅ 每个任务独立创建自己的缓存
        try (LocalTableCache cache = new LocalTableCache()) {

            // 加载数据
            cache.loadFromDataSource(dataSource);

            System.out.println("📊 任务 [" + taskId + "] 缓存大小: " + cache.size());

            // 模拟业务处理：查询 column1 = filterValue 的数据
            Student student = cache.getByKey(filterValue);
            System.out.println("🔍 任务 [" + taskId + "] 查询到 " + student.toString() + " 数据");

            // 模拟处理耗时
            Thread.sleep(2000);

            System.out.println("✅ 任务 [" + taskId + "] 处理完成");

        } catch (Exception e) {
            System.err.println("❌ 任务 [" + taskId + "] 失败: " + e.getMessage());
            e.printStackTrace();
        }
        // ✅ try-with-resources 自动调用 close()，释放本任务的缓存
        return CompletableFuture.completedFuture(null);
    }
}