package com.tao.bootproject.util;

import com.tao.bootproject.dao.entity.Student;

import javax.sql.DataSource;
import java.sql.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 本地缓存：供单个批处理任务使用，支持自动释放
 */
public class LocalTableCache implements AutoCloseable {

    // 主键索引
    private final Map<String, Student> dataMap = new HashMap<>();

    private volatile boolean released = false;

    /**
     * 从数据库加载整张表
     */
    public void loadFromDataSource(DataSource dataSource) throws SQLException {
        if (released) throw new IllegalStateException("缓存已释放");

        // 清空旧数据
        dataMap.clear();
        String sql = "SELECT id, name, age FROM student;";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = Integer.parseInt(rs.getString("id"));
                String name = rs.getString("name");
                int age = Integer.parseInt(rs.getString("age"));

                Student student = new Student(id, name, age);
                dataMap.put(String.valueOf(id), student);

            }
        }
        System.out.println("✅ 本地缓存加载完成，共 " + dataMap.size() + " 条记录");
    }

    // ==== 查询方法 ====

    public Student getByKey(String key) {
        if (released) throw new IllegalStateException("缓存已释放");
        return dataMap.get(key);
    }

    public Collection<Student> getAll() {
        if (released) throw new IllegalStateException("缓存已释放");
        return new ArrayList<>(dataMap.values());
    }

    public int size() {
        return dataMap.size();
    }

    /**
     * 释放缓存（仅供当前任务调用）
     */
    @Override
    public void close() {
        if (!released) {
            dataMap.clear();
            released = true;
            System.out.println("🗑️ 本地缓存已释放（不影响其他任务）");
        }
    }

    public boolean isReleased() {
        return released;
    }
}