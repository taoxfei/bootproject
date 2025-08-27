package com.tao.bootproject.schedule;

import com.tao.bootproject.domain.StudentStaticDomain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class StudentRefresh {
    @Autowired
    private DataSource dataSource;
    @Autowired
    private StudentStaticDomain studentStaticDomain;

    @Scheduled(cron = "0 */30 * * * ?")
    public void studentRefresh(){
        try (Connection connection = dataSource.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM student")) {
            int columnCount = resultSet.getMetaData().getColumnCount();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                if (!studentStaticDomain.getStudentConcurrentHashMap().containsKey(id)) {
                    System.out.println("===========刷新开始==========" + id);
                    Map<String, Object> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        String columnName = resultSet.getMetaData().getColumnName(i);
                        Object value = resultSet.getObject(i);
                        row.put(columnName, value);
                    }
                    studentStaticDomain.getStudentConcurrentHashMap().put(String.valueOf(id),row);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
