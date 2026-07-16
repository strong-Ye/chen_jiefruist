package com.linxian.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.linxian.common.BizException;
import com.linxian.common.ErrorCode;
import com.linxian.common.PageResult;
import com.linxian.common.Result;
import com.linxian.entity.Demo;
import com.linxian.service.DemoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

@Validated
@RestController
@RequestMapping("/api/demo")
@Tag(name = "Demo 示例", description = "连通性验证 + CRUD 示例接口，演示分页/校验/统一响应")
public class DemoController {

    private final DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @Operation(summary = "分页查询 Demo 列表")
    @GetMapping
    public Result<PageResult<Demo>> list(
            @Parameter(description = "页码", example = "1")
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @Parameter(description = "每页条数", example = "10")
            @RequestParam(defaultValue = "10") @Min(1) int size,
            @Parameter(description = "搜索关键词（模糊匹配 name）")
            @RequestParam(required = false) String keyword) {
        IPage<Demo> ipage = demoService.pageQuery(page, size, keyword);
        PageResult<Demo> pageResult = new PageResult<>(
                ipage.getCurrent(), ipage.getSize(),
                ipage.getTotal(), ipage.getPages(),
                ipage.getRecords());
        return Result.ok(pageResult);
    }

    @Operation(summary = "根据 ID 获取 Demo 详情")
    @GetMapping("/{id}")
    public Result<Demo> getById(
            @Parameter(description = "Demo ID", example = "1")
            @PathVariable @Min(1) Long id) {
        Demo demo = demoService.getById(id);
        if (demo == null) {
            throw new BizException(ErrorCode.DATA_NOT_FOUND, "Demo id=" + id + " 不存在");
        }
        return Result.ok(demo);
    }

    @Operation(summary = "创建 Demo 记录")
    @PostMapping
    public Result<Demo> create(@Valid @RequestBody DemoCreateReq req) {
        Demo demo = new Demo();
        demo.setName(req.getName());
        demo.setRemark(req.getRemark());
        demoService.save(demo);
        return Result.ok(demo);
    }

    @Operation(summary = "更新 Demo 记录")
    @PutMapping("/{id}")
    public Result<Demo> update(
            @Parameter(description = "Demo ID") @PathVariable @Min(1) Long id,
            @Valid @RequestBody DemoUpdateReq req) {
        Demo demo = demoService.getById(id);
        if (demo == null) {
            throw new BizException(ErrorCode.DATA_NOT_FOUND, "Demo id=" + id + " 不存在");
        }
        demo.setName(req.getName());
        demo.setRemark(req.getRemark());
        demoService.updateById(demo);
        return Result.ok(demo);
    }

    @Operation(summary = "删除 Demo 记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(
            @Parameter(description = "Demo ID") @PathVariable @Min(1) Long id) {
        boolean removed = demoService.removeById(id);
        if (!removed) {
            throw new BizException(ErrorCode.DATA_NOT_FOUND, "Demo id=" + id + " 不存在");
        }
        return Result.ok();
    }

    // ===== 请求体 DTO =====

    @lombok.Data
    public static class DemoCreateReq {
        @NotBlank(message = "名称不能为空")
        private String name;
        private String remark;
    }

    @lombok.Data
    public static class DemoUpdateReq {
        @NotBlank(message = "名称不能为空")
        private String name;
        private String remark;
    }
}
