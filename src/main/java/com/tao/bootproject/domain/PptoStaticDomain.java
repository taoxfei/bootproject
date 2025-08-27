package com.tao.bootproject.domain;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PptoStaticDomain {

    private ConcurrentHashMap<String, List<Map<String,Object>>> pptoConcurrentHashMap;

    public ConcurrentHashMap<String, List<Map<String, Object>>> getPptoConcurrentHashMap() {
        return pptoConcurrentHashMap;
    }

    public void setPptoConcurrentHashMap(ConcurrentHashMap<String, List<Map<String, Object>>> pptoConcurrentHashMap) {
        this.pptoConcurrentHashMap = pptoConcurrentHashMap;
    }

    @Override
    public String toString() {
        return "PptoStaticDomain{" +
                "pptoConcurrentHashMap=" + pptoConcurrentHashMap +
                '}';
    }
}
