package com.tao.bootproject.config;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.tao.bootproject.dao.StudentDao;
import com.tao.bootproject.dao.entity.Student;
import com.tao.bootproject.domain.PptoStaticDomain;
import com.tao.bootproject.domain.StudentStaticDomain;
import org.apache.poi.sl.usermodel.ObjectData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.yaml.snakeyaml.events.Event;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DataCacheConfig {
    @Autowired
    private StudentDao studentDao;
    @Autowired
    private DataSource dataSource;

    /*@Bean("studentDomain")
    public StudentStaticDomain getStudent(){
        List<Student> studentList = new ArrayList<>();
        studentList = studentDao.selectAllStudent();

        ConcurrentHashMap<String, Student> studentConcurrentHashMap = new ConcurrentHashMap<>();
        StudentStaticDomain studentStaticDomain = new StudentStaticDomain();
        for (Student student : studentList) {
            studentConcurrentHashMap.put(String.valueOf(student.getId()),student);
        }
        studentStaticDomain.setStudentConcurrentHashMap(studentConcurrentHashMap);
        for (String key : studentConcurrentHashMap.keySet()) {
            System.out.println(key + "加载完毕");
        }
        return studentStaticDomain;
    }*/
    @Bean("studentStaticDomain")
    public StudentStaticDomain getAllStudent() {
        StudentStaticDomain studentStaticDomain = null;
        try (Connection connection = dataSource.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM student")) {
            ConcurrentHashMap<String, Object> studentConcurrentHashMap = new ConcurrentHashMap<>();
            studentStaticDomain = new StudentStaticDomain();
            // 获取列名
            int columnCount = resultSet.getMetaData().getColumnCount();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = resultSet.getMetaData().getColumnName(i);
                    Object value = resultSet.getObject(i);
                    row.put(columnName, value);
                }
                studentConcurrentHashMap.put(String.valueOf(id), row);
            }
            studentStaticDomain.setStudentConcurrentHashMap(studentConcurrentHashMap);
            for (String key : studentConcurrentHashMap.keySet()) {
                System.out.println(key + "加载完毕");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return studentStaticDomain;


    }

    @Bean("pptoStaticDomain")
    public PptoStaticDomain getAllPpto() {
        PptoStaticDomain pptoStaticDomain = null;
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM ppto")) {
            Map<String,List<Map<String,Object>>> tempCache = new HashMap<>();

            ConcurrentHashMap<String, List<Map<String,Object>>> pptoConcurrentHashMap = new ConcurrentHashMap<>();
            pptoStaticDomain = new PptoStaticDomain();
            // 获取列名
            int columnCount = resultSet.getMetaData().getColumnCount();
            while (resultSet.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = resultSet.getMetaData().getColumnName(i);
                    Object value = resultSet.getObject(i);
                    row.put(columnName, value);
                }
                String key1 = (String) row.get("cardbin");
                String key2 = (String) row.get("cencod");
                String compositeKey = key1 + "|" + key2;
                tempCache.computeIfAbsent(compositeKey,k->new ArrayList<>()).add(row);
                pptoConcurrentHashMap.computeIfAbsent(compositeKey, k->new ArrayList<>()).add(row);
            }
            pptoStaticDomain.setPptoConcurrentHashMap(pptoConcurrentHashMap);
            for (String key : pptoConcurrentHashMap.keySet()) {
                System.out.println(key + "加载完毕");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pptoStaticDomain;
    }



}
