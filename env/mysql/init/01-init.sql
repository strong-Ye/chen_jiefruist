-- 初始化脚本：建库、建 t_demo 连通性验证表并写入种子数据。
-- 仅用于链路验证，后续正式开发前可删除或替换。

CREATE DATABASE IF NOT EXISTS linxian
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE linxian;

CREATE TABLE IF NOT EXISTS t_demo (
  id          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
  name        VARCHAR(64)  NOT NULL DEFAULT '' COMMENT '名称',
  remark      VARCHAR(255) NOT NULL DEFAULT '' COMMENT '备注',
  created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='连通性验证 Demo 表';

INSERT IGNORE INTO t_demo (name, remark) VALUES ('邻鲜优选', '社区生鲜拼团平台');
INSERT IGNORE INTO t_demo (name, remark) VALUES ('第一个连通性记录', '验证 前台到后台到后端到MySQL 链路');
INSERT IGNORE INTO t_demo (name, remark) VALUES ('新鲜果蔬', '示例数据，可删除');
INSERT IGNORE INTO t_demo (name, remark) VALUES ('今日特价', '示例数据，可删除');
