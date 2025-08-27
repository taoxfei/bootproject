package com.tao.bootproject.controller;

import com.tao.bootproject.Card;
import com.tao.bootproject.TestClass;
import com.tao.bootproject.TestInterface;
import com.tao.bootproject.dao.entity.Student;
import com.tao.bootproject.domain.PptoStaticDomain;
import com.tao.bootproject.domain.StudentStaticDomain;
import com.tao.bootproject.service.StudentService;
import com.tao.bootproject.util.SpringBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class BootProjectController {
    @Autowired
    private StudentService studentService;
    @Value("${testClass}")
    private String testClass;
    @Autowired
    private DataSource dataSource;
    @Autowired
    private StudentStaticDomain studentStaticDomain;
    @Autowired
    private PptoStaticDomain pptoStaticDomain;
    @Autowired
    private Card card;

    private static int count = 0;

    /*@RequestMapping(value = "/getName")
    public String getData(){
        return studentService.selectByPrimaryKey(2).toString();
    }*/
    @RequestMapping(value = "/getName")
    public String getAllData(){
        List<Map<String, Object>> resultList = new ArrayList<>();
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM student")) {

            // 获取列名
            int columnCount = resultSet.getMetaData().getColumnCount();
            while (resultSet.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = resultSet.getMetaData().getColumnName(i);
                    Object value = resultSet.getObject(i);
                    row.put(columnName, value);
                }
                resultList.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultList.toString();


    }

    @RequestMapping(value = "/getSingleData")
    public String getSingleData(int id){

        Map<String, Object> stuMap = (Map<String, Object>) studentStaticDomain.getStudentConcurrentHashMap().get(String.valueOf(id));
        if (stuMap == null) {
            System.out.println("没有对应的值");
            return "没有对应的值";
        }else {
            System.out.println("==================="+stuMap.get("id"));
            return stuMap.get("name").toString();
        }

    }
    @RequestMapping(value = "/getSinglePptoData")
    public String getSinglePptoData(String cardbin,String cencod){
        String key = cardbin + "|" + cencod;
        List<Map<String,Object>> pptoMap =  pptoStaticDomain.getPptoConcurrentHashMap().get(key);
        if (pptoMap == null) {
            System.out.println("没有对应的值");
            return "没有对应的值";
        }else {
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < pptoMap.size(); i++) {
                builder.append(pptoMap.get(i).get("vchtyp"));
            }
            System.out.println("==================="+builder.toString());
            return builder.toString();
        }

    }
    @RequestMapping(value = "/getTestData")
    public String getTestData(String cardbin,String cencod){
        LocalDateTime reqTime = LocalDateTime.now();
        int a =1;
        LocalDateTime nowTime = LocalDateTime.now();
        System.out.println(reqTime.toLocalDate());
        System.out.println(nowTime);
        if (reqTime.toLocalDate().equals(nowTime.toLocalDate())) {
            return "相同";
        }
        return "不同";
    }

    @RequestMapping("/test")
    public String test(Integer id) {

        System.out.println(card.media().getMediaName());

        return card.media().getMedia();
    }
}
