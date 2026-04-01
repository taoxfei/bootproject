package com.tao.bootproject.service;

import com.tao.bootproject.dao.VideoDao;
import com.tao.bootproject.dao.entity.Video;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VideoService {
    @Autowired
    private VideoDao videoDao;

    public List<Video> queryAll() {
        List<Video> list = videoDao.queryAll();
        return list;
    }

    public int insert(Video video) {
        int result = videoDao.insert(video);
        return result;
    }



}
