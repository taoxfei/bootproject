package com.tao.bootproject.service;

import com.tao.bootproject.dao.StudentDao;
import com.tao.bootproject.dao.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CacheService {

    @Autowired
    private StudentDao studentDao;
    public Student getCacheData()
    {
        return studentDao.selectByPrimaryKey(2);
    }
}
