# 接口与健康检查说明

> 当前仅提供连通性验证接口，不含业务接口。正式开发将按 `03-技术方案.md` 拆分为 `/api/c/**`（C端）与 `/api/b/**`（B端）。

## 一、Demo 查询接口

`GET /api/demo`

返回 `t_demo` 全量数据。

**响应示例：**

```json
[
  {
    "id": 1,
    "name": "邻鲜优选",
    "remark": "社区生鲜拼团平台",
    "createdAt": "2026-07-16T10:00:00"
  },
  {
    "id": 2,
    "name": "第一个连通性记录",
    "remark": "验证 前台→后台→后端→MySQL 链路",
    "createdAt": "2026-07-16T10:00:00"
  }
]
```

**curl：**

```bash
curl http://localhost:8080/api/demo
```

## 二、健康检查

`GET /actuator/health`

由 Spring Boot Actuator 提供，包含 `db` 组件状态。

**响应示例：**

```json
{
  "status": "UP",
  "components": {
    "db": { "status": "UP", "details": { "database": "MySQL", "validationQuery": "isValid()" } },
    "diskSpace": { "status": "UP" },
    "ping": { "status": "UP" }
  }
}
```

**curl：**

```bash
curl http://localhost:8080/actuator/health
```

## 三、前端调用方式

两个前端项目均在 `src/api/demo.ts` 中封装：

- `fetchDemos()` → `GET /api/demo`
- `fetchHealth()` → `GET /actuator/health`

开发期经 Vite 代理（`vite.config.ts`）转发到后端 8080。
