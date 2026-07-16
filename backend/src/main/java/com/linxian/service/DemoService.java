package com.linxian.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linxian.entity.Demo;
import com.linxian.mapper.DemoMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * Demo 业务服务。
 * - 分页查询 + 关键词搜索
 * - 单条查询 / 新增 / 更新 / 删除 （均由 MyBatis-Plus BaseMapper 提供）
 */
@Service
public class DemoService {

    private final DemoMapper demoMapper;

    public DemoService(DemoMapper demoMapper) {
        this.demoMapper = demoMapper;
    }

    /** 分页查询，支持按 name 模糊搜索 */
    public IPage<Demo> pageQuery(int page, int size, String keyword) {
        Page<Demo> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<Demo> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Demo::getName, keyword);
        }
        wrapper.orderByDesc(Demo::getId);
        return demoMapper.selectPage(pageParam, wrapper);
    }

    /** 根据 ID 查询，复用 BaseMapper.selectById */
    public Demo getById(Long id) {
        return demoMapper.selectById(id);
    }

    /** 新增，复用 BaseMapper.insert */
    public void save(Demo demo) {
        demoMapper.insert(demo);
    }

    /** 更新，复用 BaseMapper.updateById */
    public void updateById(Demo demo) {
        demoMapper.updateById(demo);
    }

    /** 删除，复用 BaseMapper.deleteById */
    public boolean removeById(Long id) {
        return demoMapper.deleteById(id) > 0;
    }
}
