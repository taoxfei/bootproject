package com.tao.bootproject;


import cn.hutool.core.util.ObjectUtil;
import com.tao.bootproject.dao.entity.Student;
import com.tao.bootproject.dao.entity.Teacher;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

public class MyTest {
    @Autowired
    private static Card card;
    static int count = 0;
    public static void main(String[] args) {
        List<Map<String,String>> list = new ArrayList();
        Map map = new HashMap();
        map.put("1","aa");
        map.put("2","bb");
        map.put("3","cc");
        map.put("4","add");
        list.add(map);
        map = new HashMap();
        map.put("a","1");
        map.put("b","2");
        map.put("c","3");
        map.put("d","4");
        list.add(map);
        System.out.println(list);
        for (Map<String, String> rowMap : list) {
            if(rowMap.get("a").equals("1")){
                list.remove(rowMap);
            }
        }
        System.out.println(list);
    }
}


