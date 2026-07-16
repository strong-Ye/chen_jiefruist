<<<<<<< HEAD
# 邻鲜优选（岑姐水果摊四号）

基于 `03-技术方案.md` 初始化的 **mono repo 项目骨架**，用于长期迭代。当前为最小可运行版本，仅包含「前台 / 后台 / 后端 / 数据库」四端连通性验证（**未实现任何正式业务功能**）。

## 技术栈

| 端 | 技术栈 | 说明 |
| --- | --- | --- |
| C端前台 `frontend/web` | Vue 3 + Vant + TypeScript + Vite（Node 22） | 移动端 H5，dev 端口 **5173** |
| B端后台 `frontend/admin` | Vue 3 + Element Plus + TypeScript + Vite（Node 22） | 管理后台，dev 端口 **5174** |
| 后端 `backend` | Java 8 + Spring Boot 2.7.18 + MyBatis-Plus 3.5.x + MySQL 8.0 | 端口 **8080**，含 Actuator 健康检查 |
| 本地环境 `env` | Docker Compose：MySQL 8.0 + Redis 7 | MySQL **3306** / Redis **6379** |

> 技术选型严格遵循 `03-技术方案.md`（Vue3 而非 React，MyBatis-Plus 而非 JPA）。

## 目录结构

```
岑姐水果摊四号/
├── frontend/
│   ├── web/      # C端 H5（Vue3 + Vant）
│   └── admin/    # B端管理后台（Vue3 + Element Plus）
├── backend/      # Spring Boot 后端（Java 8 + MyBatis-Plus）
├── docs/         # 架构说明、接口文档
├── env/          # Docker Compose 本地环境 + MySQL 初始化脚本
├── README.md
└── .gitignore
```

## 端口规划

| 服务 | 端口 | 访问地址 |
| --- | --- | --- |
| 后端 API | 8080 | http://localhost:8080 |
| C端前台 | 5173 | http://localhost:5173 |
| B端后台 | 5174 | http://localhost:5174 |
| MySQL | 3306 | — |
| Redis | 6379 | — |

## 本地启动

### 前置依赖

- JDK 8
- Maven 3.6+
- Node.js 22
- Docker Desktop（Windows 需开启 WSL2 后端）

### 1. 启动数据库（MySQL + Redis）

```bash
cd env
docker compose up -d
# 查看状态：docker compose ps
```

> **端口冲突提示**：若本机 3306 已被占用（如已安装本地 MySQL），`docker compose up -d` 会绑定端口失败。
> 解决办法二选一：① 停止占用 3306 的本地 MySQL；② 将 `env/docker-compose.yml` 中 `3306:3306` 改为 `3307:3306`，
> 并同步把 `backend/src/main/resources/application.yml` 的 `jdbc:mysql://localhost:3306/...` 改为 `3307`。
> 数据库账号/密码/库名（`root` / `linxian123` / `linxian`）须与 `application.yml` 保持一致。

### 2. 启动后端

```bash
cd backend
mvn spring-boot:run
# 或：mvn clean package && java -jar target/backend-0.0.1-SNAPSHOT.jar
```

### 3. 启动前端（两个终端分别执行）

```bash
cd frontend/web
npm install
npm run dev        # http://localhost:5173
```

```bash
cd frontend/admin
npm install
npm run dev        # http://localhost:5174
```

## 验证（测试命令）

后端健康检查与接口：

```bash
curl http://localhost:8080/actuator/health
# 期望返回 {"status":"UP", ...} 且 db 组件健康

curl http://localhost:8080/api/demo
# 期望返回 t_demo 种子数据数组
```

页面验证：打开 http://localhost:5173 与 http://localhost:5174，应看到「后端已连通」状态灯为绿色，并以表格/列表展示 `t_demo` 数据。

## 关于 t_demo

`t_demo` 仅用于跑通「前台页面 → 后台页面 → 后端接口 → MySQL」全链路，**不包含任何业务含义**。后续正式功能开发前可安全删除或替换：
- 删除表：在 MySQL 中 `DROP TABLE linxian.t_demo;`（或重新初始化库）
- 删除相关代码：`backend/.../entity/Demo.java`、`mapper/DemoMapper.java`、`service/DemoService.java`、`controller/DemoController.java`、`config` 可保留

## 文档

- `docs/架构说明.md`：架构、目录、端口、链路图
- `docs/api.md`：接口与健康检查说明
=======
# -4
>>>>>>> 7a2b4da7665dc89b5cdcd9af447e41a164a56892
