package com.tao.bootproject.schedule;

import com.tao.bootproject.domain.PptoStaticDomain;
import com.tao.bootproject.domain.StudentStaticDomain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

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
public class PptoRefresh {
    @Autowired
    private DataSource dataSource;
    @Autowired
    private PptoStaticDomain pptoStaticDomain;

    @Scheduled(cron = "0 */1 * * * ?")
    public void studentRefresh(){
        try (Connection connection = dataSource.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM ppto")) {

            int columnCount = resultSet.getMetaData().getColumnCount();
            while (resultSet.next()) {
                String cardBin = (String) resultSet.getString("cardbin");
                String cenCod = (String) resultSet.getString("cencod");
                String statNo = (String) resultSet.getString("statno");
                String endNo = (String) resultSet.getString("endno");
                String compositeKey = cardBin + "|" + cenCod;

                if (!pptoStaticDomain.getPptoConcurrentHashMap().containsKey(compositeKey)) {
                    System.out.println("===========新的键值刷新开始==========" + compositeKey);
                    Map<String, Object> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        String columnName = resultSet.getMetaData().getColumnName(i);
                        Object value = resultSet.getObject(i);
                        row.put(columnName, value);
                    }
                    pptoStaticDomain.getPptoConcurrentHashMap().computeIfAbsent(compositeKey, k->new ArrayList<>()).add(row);
                } else {
                    //缓存中的数据
                    List<Map<String,Object>> pptoMapList =  pptoStaticDomain.getPptoConcurrentHashMap().get(compositeKey);
                    StringBuilder statBuilder = new StringBuilder();
                    StringBuilder endBuilder = new StringBuilder();

                    for (Map<String, Object> map : pptoMapList) {
                        statBuilder.append(map.get("statno")).append("|");
                        endBuilder.append(map.get("endno")).append("|");
                    }
                    if (statBuilder.toString().contains(statNo) && endBuilder.toString().contains(endNo)) {
                        System.out.println("=====什么都不做=====");
                    } else {
                        System.out.println("===========键值相同，其他属性刷新开始==========" + compositeKey);
                        Map<String, Object> row = new HashMap<>();
                        for (int j = 1; j <= columnCount; j++) {
                            String columnName = resultSet.getMetaData().getColumnName(j);
                            Object value = resultSet.getObject(j);
                            row.put(columnName, value);
                        }
                        pptoStaticDomain.getPptoConcurrentHashMap().computeIfAbsent(compositeKey, k->new ArrayList<>()).add(row);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
