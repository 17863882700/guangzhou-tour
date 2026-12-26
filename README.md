# 基于 SpringBoot + Vue3 的广州旅游文化网

面向广州文旅宣传与信息展示的实训项目，分为游客前台门户与管理员后台两部分，涵盖景点、美食、非遗、攻略、公告、轮播图与评论互动等模块。

## 一、技术栈

### 后端
- Java 17 + Spring Boot 3.4.13
- 原生 MyBatis（mybatis-spring-boot-starter 3.0.4）+ MySQL 8.0
- spring-security-crypto（BCrypt 密码加密，未启用完整 Security 过滤链）
- 轻量自定义 Token 鉴权（拦截器校验，无状态会话）
- Lombok、spring-boot-starter-validation

### 前端
- Vue 3.4 + Vue Router 4 + Axios
- Vite 5 构建与开发服务器，`/api` 代理到后端 8080
- 纯 CSS 响应式布局 + 内联柱状图组件，无 UI 框架依赖

### 数据库
- MySQL 8.0，库名 `guangzhou_tour`，字符集 utf8mb4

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
├── backend/guangzhou-tour-backend/
│   ├── src/main/java/com/gz/tour/
│   │   ├── common/        # 统一返回 Result、全局异常处理
│   │   ├── config/       # 跨域、拦截器、加密配置、密码迁移器
│   │   ├── controller/    # 前台接口
│   │   ├── controller/admin/  # 后台管理接口
│   │   ├── entity/       # 实体
│   │   ├── mapper/       # MyBatis 接口
│   │   ├── service/      # 业务接口与实现
│   │   ├── dto/          # 请求/响应 DTO、分页结构
│   │   └── util/         # Token 工具
│   └── src/main/resources/
│       ├── application.yaml
│       ├── mapper/*.xml
│       └── sql/schema.sql
└── frontend/
    ├── src/
    │   ├── layout/       # 前台/后台布局
    │   ├── views/site/   # 前台页面
    │   ├── views/admin/  # 后台页面
    │   ├── components/   # 封面图、画廊、柱状图、评论区等组件
    │   ├── api/         # Axios 接口封装
    │   ├── store/        # 登录态、提示状态
    │   ├── router/
    │   └── styles/
    └── vite.config.js
```

## 四、环境要求

- JDK 17（后端）
- Node.js 18+ / 22（前端）
- MySQL 8.0，本机 `127.0.0.1:3306`

## 五、数据库初始化

1. 启动 MySQL，使用 root（或其他有权限账号）连接。
2. 执行建表与种子数据脚本：`backend/guangzhou-tour-backend/src/main/resources/sql/schema.sql`

```powershell
& "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -uroot -p < schema.sql
```

脚本会自动创建库 `guangzhou_tour` 并写入景点、美食、非遗、攻略、评论、轮播、公告等初始数据。初始账号密码为明文，后端启动时 `PasswordMigrationRunner` 会自动转为 BCrypt 哈希存储。

数据库连接配置位于 `application.yaml`，如本机账号/密码不同，请先修改：

```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/guangzhou_tour?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true
    username: root
    password: root123456
```

## 六、本地启动（Windows PowerShell）

### 1. 启动后端（端口 8080，上下文路径 `/api`）

```powershell
# 配置 JDK17（按实际安装路径）
$env:JAVA_HOME="C:\Users\win10\Java\jdk-17"
$env:Path="$env:JAVA_HOME\bin;$env:Path"

cd backend\guangzhou-tour-backend
.\mvnw.cmd spring-boot:run
```

编译检查：

```powershell
.\mvnw.cmd -DskipTests compile
```

### 2. 启动前端（端口 5173）

```powershell
cd frontend
npm install
npm run dev
```

浏览器访问 `http://localhost:5173`，前端通过 Vite 代理把 `/api` 与 `/uploads` 请求转发到 `http://127.0.0.1:8080`。

### 图片上传说明
- 后台图片上传：`POST /api/admin/upload/image`（管理员）；用户头像上传：`POST /api/auth/upload/avatar`（登录即可），均为 multipart 字段名 `file`，仅支持 jpg/jpeg/png/gif/webp，单文件不超过 5MB。
- 文件保存在后端运行目录下的 `uploads/` 目录，返回相对路径 `/uploads/文件名`，由后端静态资源接口对外提供。
- 封面/轮播图为单图上传；景点图集、美食图集支持多选连续上传，多张图片以逗号分隔存入 `images` 字段，可在后台逐张移除；个人资料页支持昵称修改与头像上传。

## 七、内置账号

| 角色 | 账号 | 密码 | 说明 |
|---|---|---|---|
| 管理员 | admin | 123456 | 可进入后台 `/admin` |
| 游客 | guest | 123456 | 前台浏览与评论 |

## 八、接口约定

- 后端基础路径：`http://127.0.0.1:8080/api`
- 统一返回结构：

```json
{ "code": 200, "message": "success", "data": {} }
```

- 需登录接口在请求头携带：`Authorization: Bearer <token>`
- 主要接口前缀：`/auth`、`/scenic`、`/food`、`/heritage`、`/strategy`、`/banner`、`/notice`、`/comment`，后台管理接口位于 `/admin/**`，由拦截器校验管理员角色。
- 完整接口字段与示例见同目录《接口清单.md》。

## 九、生产打包与部署

### 后端打包

```powershell
.\mvnw.cmd -DskipTests package
# 产物：target/guangzhou-tour-backend-0.0.1-SNAPSHOT.jar
java -jar target/guangzhou-tour-backend-0.0.1-SNAPSHOT.jar
```

### 前端打包

```powershell
cd frontend
npm run build
# 产物：frontend/dist/，可由 Nginx 托管静态资源
```

Nginx 参考配置：将前端静态资源指向 `dist`，并把 `/api` 反向代理到后端 `http://127.0.0.1:8080`，避免跨域。

## 十、常见问题

- **后端启动报数据库连接失败**：确认 MySQL 已启动、`application.yaml` 中账号密码与库名正确。
- **页面接口 404**：确认后端已启动，前端代理目标端口为 8080。
- **图片不显示**：景点、美食、非遗、攻略、轮播图配图存于后端 `uploads/` 目录，经 `/uploads/**` 静态映射对外访问；若图片地址失效，前端会自动回退为渐变占位图。
- **后台进不去**：需使用管理员账号登录；普通游客角色会被路由守卫拦截。
