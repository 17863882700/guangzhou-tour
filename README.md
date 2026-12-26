# 基于 SpringBoot + Vue3 的广州旅游文化网

面向广州文旅宣传与信息展示的实训项目，分为游客前台门户与管理员后台两部分，涵盖景点、美食、非遗、攻略、公告、轮播图与评论互动等模块。前端 SPA 构建后并入后端静态资源目录，由后端同源托管，线上无需独立 Nginx 或静态站。

## 一、技术栈

### 后端
- Java 17 + Spring Boot 3.4.13
- 原生 MyBatis（mybatis-spring-boot-starter 3.0.4）
- 本地 MySQL 8.0；线上 Render 托管 PostgreSQL（同一套代码按数据源 URL 切换驱动）
- spring-security-crypto（BCrypt 密码加密，未启用完整 Security 过滤链）
- 轻量自定义 Token 鉴权（拦截器校验，无状态会话）
- Lombok、spring-boot-starter-validation

### 前端
- Vue 3.4 + Vue Router 4（history 模式）+ Axios
- Vite 5 构建；打包产物输出到后端 `src/main/resources/static`，由后端同源托管
- 纯 CSS 响应式布局 + 内联柱状图组件，无 UI 框架依赖

### 数据库
- 本地：MySQL 8.0，库名 `guangzhou_tour`，字符集 utf8mb4
- 线上：Render 免费 PostgreSQL，脚本 `sql/schema-postgres.sql` 建表并写入种子数据

## 二、功能清单

### 游客前台
| 模块 | 功能 |
|---|---|
| 首页 | 轮播大图、公告、板块快捷入口、收录数据统计条、热门景点/美食/攻略卡片、景点热度排行 |
| 景点资讯 | 行政区筛选、关键词搜索、热度排序、详情（介绍/开放时间/票价/亮点/高清图集） |
| 岭南美食 | 分类筛选、文化故事与来源、详情多图画廊浏览 |
| 非遗科普 | 四大非遗图文介绍、文化时间线分段展示、短视频嵌入播放 |
| 游玩攻略 | 官方攻略列表与详情 |
| 评论互动 | 登录后提交评论、1–5 分打分、评论分页、管理员置顶 |
| 个人资料 | 登录后查看/修改昵称、上传头像，评论列表展示头像 |
| 数据可视化 | 热门景点访问热度横向柱状图 |
| 响应式 | 自动适配电脑、平板、手机 |

### 管理后台
| 模块 | 功能 |
|---|---|
| 内容管理 | 景点 / 美食 / 非遗 / 攻略 / 轮播图 / 公告 的新增、修改、删除、查询，封面/图集图片本地上传 |
| 评论审核 | 查看、通过、驳回、删除、置顶评论 |
| 数据统计 | 各类目数量统计卡片 + 景点热度 Top 5 图表 |
| 登录鉴权 | 管理员登录态与角色拦截，非管理员不可进入后台 |

## 三、目录结构

```
guangzhou-tour/
├── Dockerfile                       # Render 多阶段构建：Node 构建前端 → Maven 打包后端 → JRE 运行
├── .dockerignore
├── backend/guangzhou-tour-backend/
│   ├── src/main/java/com/gz/tour/
│   │   ├── common/        # 统一返回 Result、全局异常处理
│   │   ├── config/        # 跨域、拦截器、加密配置、密码迁移器
│   │   ├── controller/    # 前台接口 + SPA 回退控制器
│   │   ├── controller/admin/  # 后台管理接口
│   │   ├── entity/       # 实体
│   │   ├── mapper/       # MyBatis 接口
│   │   ├── service/      # 业务接口与实现
│   │   ├── dto/           # 请求/响应 DTO、分页结构
│   │   └── util/          # Token 工具
│   └── src/main/resources/
│       ├── application.yaml        # 数据源/端口/初始化模式全部环境变量化
│       ├── mapper/*.xml
│       └── sql/
│           ├── schema.sql          # MySQL 本地脚本
│           └── schema-postgres.sql  # PostgreSQL 线上建表 + 种子数据
├── frontend/
│   ├── src/
│   │   ├── layout/        # 前台/后台布局
│   │   ├── views/site/   # 前台页面
│   │   ├── views/admin/  # 后台页面
│   │   ├── components/    # 封面图、画廊、柱状图、评论区等组件
│   │   ├── api/         # Axios 接口封装
│   │   ├── store/        # 登录态、提示状态
│   │   ├── router/
│   │   └── styles/
│   └── vite.config.js    # 打包产物指向后端 static 目录
└── uploads 配图存于 backend/guangzhou-tour-backend/uploads/，随仓库提交
```

## 四、环境变量

后端 `application.yaml` 全部支持环境变量覆盖，未设置时使用本地 MySQL 默认值：

| 变量 | 说明 | 本地默认 | 线上（Render）取值 |
|---|---|---|---|
| `PORT` | 服务监听端口 | `8080` | Render 自动注入，无需手填 |
| `DB_DRIVER` | 数据源驱动 | `com.mysql.cj.jdbc.Driver` | `org.postgresql.Driver` |
| `DB_URL` | JDBC 连接串 | 本地 MySQL `guangzhou_tour` | Render PostgreSQL JDBC 串 |
| `DB_USER` | 数据库账号 | `root` | Render PG 用户名 |
| `DB_PASSWORD` | 数据库密码 | `root123456` | Render PG 密码 |
| `DB_INIT_MODE` | 是否启动时执行初始化脚本 | `never` | 首次播种设 `always`，跑完改回 `never` |

## 五、本地启动（Windows PowerShell）

### 1. 准备工具
- JDK 17（后端）
- Node.js 18+ / 22（前端）
- MySQL 8.0，本机 `127.0.0.1:3306`

### 2. 初始化本地 MySQL
执行 `backend/guangzhou-tour-backend/src/main/resources/sql/schema.sql`，自动建库并写入景点、美食、非遗、攻略、评论、轮播、公告等初始数据。初始账号为明文，后端启动时 `PasswordMigrationRunner` 自动转为 BCrypt 哈希。

### 3. 开发模式（前后端分离）
```powershell
# 后端（端口 8080）
$env:JAVA_HOME="C:\Users\win10\Java\jdk-17"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
cd backend\guangzhou-tour-backend
.\mvnw.cmd spring-boot:run

# 前端（端口 5173，另开终端）
cd frontend
npm install
npm run dev
```
浏览器访问 `http://localhost:5173`，Vite 把 `/api` 与 `/uploads` 代理到后端 `http://127.0.0.1:8080`。

### 4. 同源打包验证
```powershell
cd frontend
npm run build          # 产物输出到后端 static 目录
cd ..\backend\guangzhou-tour-backend
.\mvnw.cmd -DskipTests package
java -jar target/guangzhou-tour-0.0.1-SNAPSHOT.jar
```
访问 `http://localhost:8080`，前端 SPA 与接口同域提供。

## 六、部署到 Render

### 1. 创建 PostgreSQL 数据库
1. 登录 Render 控制台 `dashboard.render.com`，进入对应 Workspace。
2. **New → PostgreSQL**，填写名称（如 `guangzhou-tour-db`），区域就近选择，免费 Plan 即可，创建。
3. 创建后在 **Connections** 页记录：Host、Port、Database、Username、Password。

### 2. 创建 Web Service（关联 GitHub 仓库）
1. **New → Web Service**，选择 GitHub 仓库 `17863882700/guangzhou-tour`。
2. 配置：
   - **Name**：`guangzhou-tour`
   - **Runtime**：`Docker`（仓库根已提供 `Dockerfile`，多阶段构建前端与后端）
   - **Build Command**：留空（Dockerfile 内完成构建）
   - **Start Command**：留空（镜像入口 `java -jar app.jar`）
3. **Environment Variables** 填写：

| Key | Value |
|---|---|
| `DB_DRIVER` | `org.postgresql.Driver` |
| `DB_URL` | `jdbc:postgresql://<PG Host>:<PG Port>/<Database>?sslmode=require` |
| `DB_USER` | Render PG Username |
| `DB_PASSWORD` | Render PG Password |
| `DB_INIT_MODE` | 首次部署填 `always` |

4. 点击 **Create Web Service**，等待构建与启动。

### 3. 初始化线上数据
- 首次 `DB_INIT_MODE=always` 启动时，`schema-postgres.sql` 自动建表并写入种子数据。
- 确认前台页面、景点/美食/非遗配图、后台登录均正常后，把 `DB_INIT_MODE` 改为 `never` 并重新部署，避免每次重启清空后台新增内容。

### 4. 访问与校验
- 线上地址形如 `https://guangzhou-tour.onrender.com`。
- 校验：首页可打开、`/api/health` 返回正常、景点/美食/非遗列表有数据、配图 `/uploads/*.png` 可加载、管理员可登录后台 `/admin`。

### 说明与限制
- Render 免费 Web Service 15 分钟无访问会休眠，冷启动需等待数十秒；免费 PostgreSQL 有容量与有效期限制。
- 免费实例磁盘为临时存储：后台新上传的图片在重新部署/重启后可能丢失；随仓库提交的 17 张配图位于 `uploads/`，镜像内已携带，不受此影响。

## 七、内置账号

| 角色 | 账号 | 密码 | 说明 |
|---|---|---|---|
| 管理员 | admin | 123456 | 可进入后台 `/admin` |
| 游客 | guest | 123456 | 前台浏览与评论 |

## 八、接口约定

- 后端基础路径：`/api`（线上同源，开发模式经 Vite 代理）
- 统一返回结构：

```json
{ "code": 200, "message": "success", "data": {} }
```

- 需登录接口在请求头携带：`Authorization: Bearer <token>`
- 主要接口前缀：`/auth`、`/scenic`、`/food`、`/heritage`、`/strategy`、`/banner`、`/notice`、`/comment`，后台管理接口位于 `/api/admin/**`，由拦截器校验管理员角色。
- 完整接口字段与示例见同目录《接口清单.md》。

## 九、常见问题

- **后端启动报数据库连接失败**：确认环境变量 `DB_URL/DB_USER/DB_PASSWORD/DB_DRIVER` 与数据库服务状态正确；本地 MySQL 需已启动。
- **页面接口 404**：确认后端已启动；同源打包时检查前端产物已并入后端 `static` 目录。
- **图片不显示**：配图存于后端 `uploads/` 目录，经 `/uploads/**` 静态映射对外访问；若地址失效，前端自动回退渐变占位图。
- **后台进不去**：需使用管理员账号登录；普通游客角色会被路由守卫拦截。
