package com.tao.bootproject.domain;

import com.tao.bootproject.dao.entity.Student;

import java.util.concurrent.ConcurrentHashMap;

public class StudentStaticDomain {

    private ConcurrentHashMap<String, Object> studentConcurrentHashMap;

    public ConcurrentHashMap<String, Object> getStudentConcurrentHashMap() {
        return studentConcurrentHashMap;
    }

    public void setStudentConcurrentHashMap(ConcurrentHashMap<String, Object> studentConcurrentHashMap) {
        this.studentConcurrentHashMap = studentConcurrentHashMap;
    }

    @Override
    public String toString() {
        return "StudentStaticDomain{" +
                "studentConcurrentHashMap=" + studentConcurrentHashMap +
                '}';
    }
}
