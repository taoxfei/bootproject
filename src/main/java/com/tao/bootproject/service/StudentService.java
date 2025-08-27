package com.tao.bootproject.service;

import com.tao.bootproject.Card;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.tao.bootproject.dao.StudentDao;
import com.tao.bootproject.dao.entity.Student;
import org.springframework.web.bind.annotation.RequestMapping;

@Service
public class StudentService{

    @Autowired
    private StudentDao studentDao;


    @RequestMapping("/selectstudent")
    public Student selectByPrimaryKey(Integer id) {
        return studentDao.selectByPrimaryKey(id);
    }


    

}
