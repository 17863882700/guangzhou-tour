# ============================================================
# 广州旅游文化网 —— Render 多阶段构建镜像
# 阶段 1：Node 构建前端 SPA，产物输出到后端 static 目录
# 阶段 2：Maven 打包后端可执行 jar（内含前端静态资源）
# 阶段 3：JRE 运行时，仅携带 jar 与随仓库提交的配图
# ============================================================

# ---------- 阶段 1：构建前端 ----------
FROM node:22-alpine AS frontend
WORKDIR /app/frontend
COPY frontend/package.json frontend/package-lock.json ./
RUN npm ci
COPY frontend/ ./
# vite 配置 outDir 为 ../backend/guangzhou-tour-backend/src/main/resources/static
RUN npm run build

# ---------- 阶段 2：打包后端 ----------
FROM maven:3.9-eclipse-temurin-17 AS backend
WORKDIR /app/backend/guangzhou-tour-backend
COPY backend/guangzhou-tour-backend/pom.xml ./
# 先拉取依赖，再拷贝源码与前端产物
RUN mvn -B dependency:go-offline || true
COPY backend/guangzhou-tour-backend/src ./src
COPY --from=frontend /app/backend/guangzhou-tour-backend/src/main/resources/static ./src/main/resources/static
RUN mvn -B -DskipTests package

# ---------- 阶段 3：运行时 ----------
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=backend /app/backend/guangzhou-tour-backend/target/*.jar app.jar
# 随仓库提交的配图（/uploads/** 静态映射到运行目录 uploads/）
COPY backend/guangzhou-tour-backend/uploads ./uploads
EXPOSE 8080
# Render 注入 PORT 环境变量；应用 server.port=${PORT:8080}
ENTRYPOINT ["sh", "-c", "java -jar app.jar"]
