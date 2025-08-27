package com.tao.bootproject.dao.entity;

import lombok.Data;

@Data
public class Teacher {
    /**
     * 教师号
     */
    private Integer id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 年龄
     */
    private Integer age;
}
