package com.linxian.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * t_demo 实体 —— 演示完整 CRUD + 分页。
 * 后续正式开发可按此模板扩展业务实体。
 */
@Data
@TableName("t_demo")
@Schema(description = "Demo 示例实体")
public class Demo {

    @TableId(type = IdType.AUTO)
    @Schema(description = "主键 ID", example = "1")
    private Long id;

    @Schema(description = "名称", example = "邻鲜优选")
    private String name;

    @Schema(description = "备注", example = "第一个连通性记录")
    private String remark;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间", example = "2026-07-16 12:00:00")
    private LocalDateTime createdAt;
}
