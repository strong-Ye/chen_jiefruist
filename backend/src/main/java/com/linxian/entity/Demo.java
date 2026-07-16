package com.linxian.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * t_demo 连通性 Demo 实体。
 * 仅用于验证「前端页面 → 后端接口 → MySQL」链路，后续正式开发前可删除或替换。
 */
@Data
@TableName("t_demo")
public class Demo {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String remark;

    private LocalDateTime createdAt;
}
