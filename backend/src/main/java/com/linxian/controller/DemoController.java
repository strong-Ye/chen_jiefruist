package com.linxian.controller;

import com.linxian.entity.Demo;
import com.linxian.service.DemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    private final DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    /**
     * 连通性 Demo 接口：返回 t_demo 全量数据。
     * 前台(web)与后台(admin)均调用此接口验证链路。
     */
    @GetMapping
    public List<Demo> list() {
        return demoService.listAll();
    }
}
