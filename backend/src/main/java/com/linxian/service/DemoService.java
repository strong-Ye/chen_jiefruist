package com.linxian.service;

import com.linxian.entity.Demo;
import com.linxian.mapper.DemoMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DemoService {

    private final DemoMapper demoMapper;

    public DemoService(DemoMapper demoMapper) {
        this.demoMapper = demoMapper;
    }

    /**
     * 查询 t_demo 全量数据（仅连通性验证用）。
     */
    public List<Demo> listAll() {
        return demoMapper.selectList(null);
    }
}
