---
name: 岑姐水果摊四号-基于03技术方案的mono repo骨架与连通性Demo
overview: 以 03-技术方案.md 为准，从 0 初始化一个可长期迭代的 mono repo 骨架：frontend/web(Vue3+Vant) / frontend/admin(Vue3+ElementPlus) / backend(Spring Boot 2.7.18+MyBatis-Plus+MySQL) / docs / env(docker-compose)。用 t_demo 表跑通"前台页面—后台页面—后端接口—MySQL"全链路，并暴露健康检查；不写正式业务功能，全程小步提交，最后补 README/.gitignore/启动与测试命令并给出 git status 与首次 commit 建议。
design:
  architecture:
    component: tdesign
  styleKeywords:
    - Mobile-first
    - Fresh Green
    - Clean Minimal
    - Card-based
    - Admin Dashboard
    - Lightweight
  fontSystem:
    fontFamily: PingFang SC
    heading:
      size: 20px
      weight: 600
    subheading:
      size: 16px
      weight: 500
    body:
      size: 14px
      weight: 400
  colorSystem:
    primary:
      - "#07C160"
      - "#1989FA"
    background:
      - "#F7F8FA"
      - "#FFFFFF"
    text:
      - "#323233"
      - "#969799"
    functional:
      - "#07C160"
      - "#EE0A24"
      - "#FF976A"
      - "#1989FA"
todos:
  - id: scaffold-dirs
    content: 创建 mono repo 根目录骨架（frontend/web、frontend/admin、backend、docs、env 及 .gitkeep）
    status: completed
  - id: backend-skeleton
    content: 搭建 backend Spring Boot 最小骨架：pom、启动类、t_demo 实体/Mapper/Service/Controller、CORS、Actuator、application.yml
    status: completed
    dependencies:
      - scaffold-dirs
  - id: frontend-web
    content: 搭建 frontend/web（Vue3+Vant+TS），调用 /api/demo 展示 t_demo 与连通状态
    status: completed
    dependencies:
      - scaffold-dirs
  - id: frontend-admin
    content: 搭建 frontend/admin（Vue3+ElementPlus+TS），用 el-table 展示 /api/demo 数据
    status: completed
    dependencies:
      - scaffold-dirs
  - id: env-compose
    content: 编写 env/docker-compose（MySQL+Redis）与 mysql/init SQL（建库、t_demo、种子数据）
    status: completed
    dependencies:
      - scaffold-dirs
  - id: docs-root
    content: 补 README、.gitignore 与本地启动/测试命令文档（含 docs/ 说明）
    status: completed
    dependencies:
      - scaffold-dirs
  - id: verify-fix
    content: 运行检查并修复启动问题；用 [mcp:Playwright MCP Server] 验证页面与 /actuator/health，输出 git status 与首条 commit 建议
    status: completed
    dependencies:
      - backend-skeleton
      - frontend-web
      - frontend-admin
      - env-compose
      - docs-root
---

## 用户需求

基于 `03-技术方案.md`，从 0 初始化一个可长期迭代的 mono repo 项目骨架，并跑通"前台—后台—后端—数据库"全链路连通性。当前工作区仅有技术方案文档，无任何代码，所有内容均为新建。

## 产品概述

在 mono repo 根下建立五个一级目录：`frontend/web`（C端 H5）、`frontend/admin`（B端管理后台）、`backend`（Spring Boot 后端）、`docs`（文档）、`env`（Docker 本地环境）。同时提供一个 `t_demo` 连通性 Demo 与后端健康检查，肉眼可验证四端已连通；不实现任何正式业务功能，`t_demo` 仅作链路验证，后续可删除或替换。

## 核心功能

- 创建 mono repo 根目录骨架（frontend/web、frontend/admin、backend、docs、env）。
- 最小可运行后端：Spring Boot 2.7.18 单模块，提供 `GET /api/demo` 查询接口与 `/actuator/health` 健康检查。
- 最小可运行前台（Vue3 + Vant H5）与后台（Vue3 + Element Plus）：均调用 `/api/demo` 展示 `t_demo` 数据并展示后端连通状态。
- 数据库连通性 Demo：MySQL 中建 `t_demo` 表并写入种子数据，后端经 MyBatis-Plus 读取返回。
- 本地一键环境：Docker Compose 起 MySQL 8.0 与 Redis 7。
- 工程文档：README、.gitignore、本地启动命令、测试命令。
- 运行检查与修复，最终给出 `git status` 与建议的首条 commit message。

## 技术栈选型

- 仓库形态：mono repo（根目录聚合前端两项目、后端、文档、环境）。
- 后端：`Java 8` + `Spring Boot 2.7.18`（Maven 单模块）+ `MyBatis-Plus 3.5.x` + `MySQL 8.0` + `spring-boot-starter-actuator` + `Lombok` + `Hutool`；Spring Security + JWT 仅引入依赖占位，Demo 阶段不接鉴权；可选引入 Knife4j。根包名 `com.linxian`。
- 前端通用：`TypeScript` + `Axios` + `ESLint` + `Prettier`，`Node.js 22`，`Vite` 构建。
- 前台 `frontend/web`：Vue 3 + Vant UI（移动端 H5），dev 端口 **5173**。
- 后台 `frontend/admin`：Vue 3 + Element Plus，dev 端口 **5174**。
- 环境 `env`：`Docker Compose` 起 `MySQL 8.0`（3306）+ `Redis 7`（6379）。
- 端口约定：backend 8080 / web 5173 / admin 5174 / MySQL 3306 / Redis 6379。

## 实现方案

- **后端**：单模块 Maven 工程。新建 `Demo` 实体（`@TableName("t_demo")`），`DemoMapper extends BaseMapper<Demo>`，`DemoController` 暴露 `GET /api/demo` 返回全表数据；通过全局 `CorsConfig` 放行 5173/5174 前端域；`application.yml` 配置 `server.port=8080`、Druid/Hikari 数据源连 MySQL、`management.endpoints.web.exposure.include=health`、JPA 无关（用 MyBatis-Plus）。
- **数据库初始化**：在 `env/mysql/init/01-init.sql` 中 `CREATE DATABASE linxian`、`CREATE TABLE t_demo(...)`、`INSERT` 若干种子行；Docker Compose 将该目录挂载到 `/docker-entrypoint-initdb.d`，首次启动自动建库建表灌数。
- **前端**：两个 Vite 工程各自配置 `/api` 代理到 `http://localhost:8080`（开发期避免跨域），同时在后端 CORS 放开双端口作为兜底。页面 `onMounted` 调 `axios.get('/api/demo')`，分别用 Vant 列表/卡片与 Element Plus `el-table` 渲染，并展示"后端连通/健康检查"状态与数据条数。
- **健康检查**：后端 Actuator `health` 包含 `db` 组件；两前端顶部显示连通指示灯与 `/actuator/health` 的 `status`。
- **性能与可靠性**：仅单表全量 `SELECT`，数据量极小，无 N+1/分页问题；CORS 仅放行指定开发端口，不 `*` 通配；MySQL 连接参数 `serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true`，规避驱动与时区问题。
- **可扩展性**：包结构 `com.linxian.{controller,entity,mapper,service,config}` 与 `/api/c`、`/api/b` 路由前缀为后续正式模块预留；前端目录 `api/`、`types/` 分离便于后续接口扩展；`t_demo` 隔离在 Demo 包，删除不影响其他模块。

## 实现注意

- 复用 03 文档既定栈（Vue3 + MyBatis-Plus），不引入 React/JPA，避免与方案冲突。
- 空目录用 `.gitkeep` 占位以纳入 git。
- 启动顺序：先 `docker compose up -d` 起库，再启后端与前端的 `npm run dev`；验证时若连不上，优先检查 MySQL 容器健康、驱动类、时区与 CORS。
- 不写任何业务 CRUD/鉴权/支付逻辑，保持"最小可运行 + 连通 Demo"边界。

## 架构设计

```mermaid
flowchart LR
  W[frontend/web:5173] -->|GET /api/demo| B[backend:8080]
  A[frontend/admin:5174] -->|GET /api/demo| B
  B -->|MyBatis-Plus| DB[(MySQL:3306 t_demo)]
  B -->|Actuator| H[/actuator/health]
  B -.可选.-> R[(Redis:6379)]
```

## 目录结构

```
岑姐水果摊四号/
├── frontend/
│   ├── web/                         # [NEW] C端 H5（Vue3 + Vant + TS + Vite）
│   │   ├── package.json             # 依赖与脚本 dev/build/lint
│   │   ├── vite.config.ts           # dev port 5173，/api 代理 → 8080
│   │   ├── tsconfig.json / tsconfig.node.json
│   │   ├── index.html
│   │   ├── .eslintrc.cjs / .prettierrc.json
│   │   └── src/
│   │       ├── main.ts              # 挂载 App，引入 Vant
│   │       ├── App.vue              # 调 /api/demo，Vant 列表展示 + 连通状态
│   │       ├── api/demo.ts          # axios 封装
│   │       └── types/demo.ts        # Demo 类型
│   └── admin/                       # [NEW] B端后台（Vue3 + Element Plus + TS + Vite）
│       ├── package.json
│       ├── vite.config.ts           # dev port 5174，/api 代理 → 8080
│       ├── tsconfig.json
│       ├── index.html
│       └── src/
│           ├── main.ts              # 挂载 App，引入 Element Plus
│           ├── App.vue              # el-table 展示 /api/demo + 连通状态
│           ├── api/demo.ts
│           └── types/demo.ts
├── backend/                         # [NEW] Spring Boot 2.7.18 单模块（Java 8）
│   ├── pom.xml                      # Boot 父工程 + mybatis-plus/mysql/actuator/lombok/hutool
│   ├── .mvn/                        # Maven Wrapper（可选）
│   └── src/main/
│       ├── java/com/linxian/
│       │   ├── BackendApplication.java     # 启动类
│       │   ├── controller/DemoController.java  # GET /api/demo
│       │   ├── entity/Demo.java             # @TableName("t_demo")
│       │   ├── mapper/DemoMapper.java        # extends BaseMapper<Demo>
│       │   ├── service/DemoService.java       # 查询封装
│       │   └── config/CorsConfig.java         # 放行 5173/5174
│       └── resources/
│           ├── application.yml               # port=8080, datasource, actuator
│           └── banner.txt                    # 可选
├── docs/                            # [NEW]
│   ├── 架构说明.md                  # 目录树、端口表、链路图
│   └── api.md                       # /api/demo 与 /actuator/health 说明
├── env/                             # [NEW]
│   ├── docker-compose.yml           # mysql:8.0 + redis:7
│   ├── .env.example                 # DB/Redis 连接参数模板
│   └── mysql/init/01-init.sql       # 建库、建 t_demo、种子数据
├── README.md                        # [NEW] 技术栈/目录/端口/启动与测试命令/t_demo 说明
├── .gitignore                       # [NEW] Java/Maven/Node/Docker/IDE
└── （各空目录 .gitkeep）
```

## 关键代码结构

```java
// Demo 实体（MyBatis-Plus），映射 t_demo
@TableName("t_demo")
public class Demo {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String remark;
    private LocalDateTime createdAt;
    // getters / setters
}

// 接口契约：返回 t_demo 全量数据
@RestController
@RequestMapping("/api/demo")
public class DemoController {
    @GetMapping
    public List<Demo> list();
}
```

## 设计概述

本方案严格遵循 `03-技术方案.md`：C端 `frontend/web` 采用 **Vant UI**（移动端 H5，绿色生鲜风格），B端 `frontend/admin` 采用 **Element Plus**（管理后台，专业简洁）。`framework` 取 Vue3，`component` 属性受设计系统预设列表限制，落地以技术方案指定的 Vant / Element Plus 为准。两页面均为连通性验证页，UI 保持轻量、清晰、可长期复用为各端首页骨架。

## C端前台（frontend/web，移动端 H5）

- 顶部状态条：后端连通指示灯（绿/红）+ "健康检查"文案与 `/actuator/health` 状态。
- 主体：Vant `van-cell-group` / `van-card` 卡片列表渲染 `t_demo` 数据（名称、备注、创建时间），空数据展示占位。
- 底部：端口与接口说明。移动优先、单列纵向布局、卡片圆角与轻阴影。

## B端后台（frontend/admin，桌面管理）

- 顶部：标题栏 + 后端连通状态徽标。
- 主体：Element Plus `el-table` 展示 `t_demo`（列：ID、名称、备注、创建时间），带加载态与错误提示。
- 布局：左侧留白占位（后续做菜单）、右侧内容区，桌面端居中卡片容器，体现管理后台专业感。

## 交互与响应式

- 两页 `onMounted` 并发请求 `/api/demo` 与 `/actuator/health`，加载中骨架/Spinner，失败回退错误态；连通灯随结果切换。
- C端按 375px 移动视口设计，B端按 ≥1280px 桌面设计，均做基础响应式收拢。
- 微交互：卡片/表格 hover 高亮、状态灯呼吸动画，整体克制不花哨。

## 可用扩展

### MCP

- **Playwright MCP Server**
- 目的：在本地启动前后端与数据库后，打开两个前端页面与后端 `/actuator/health`，截图并断言 `t_demo` 数据已渲染、健康状态为 UP，确认四端链路跑通。
- 预期结果：验证 frontend/web 与 frontend/admin 均成功展示 `t_demo` 数据、连通指示灯为绿；后端 `/actuator/health` 返回 `{"status":"UP"}` 且 `db` 组件健康，据此确认链路连通并暴露启动问题。