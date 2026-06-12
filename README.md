# 健康检查系统 (Health Check System)

一个基于 Spring Boot + Vue 3 的健康检查管理系统。

## 项目结构

```
health-check/
├── backend/          # 后端 - Spring Boot 3 + MyBatis
├── frontend/         # 前端 - Vue 3 + Vite
└── README.md
```

## 技术栈

### 后端
- **框架:** Spring Boot 3.5.11
- **持久层:** MyBatis + MySQL
- **认证:** JWT (JSON Web Token)
- **构建工具:** Maven
- **Java 版本:** 21

### 前端
- **框架:** Vue 3.5
- **构建工具:** Vite 8
- **路由:** Vue Router 5
- **HTTP 客户端:** Axios
- **Node 版本:** ^20.19.0 || >=22.12.0

## 快速开始

### 后端

```bash
cd backend

# 使用 Maven Wrapper 启动
./mvnw spring-boot:run

# 或使用本地 Maven
mvn spring-boot:run
```

后端默认运行在 `http://localhost:8080`

### 前端

```bash
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev

# 构建生产版本
npm run build
```

前端开发服务器默认运行在 `http://localhost:5173`

## 环境要求

- **Java** 21+
- **Node.js** 20.19+ 或 22.12+
- **MySQL** 数据库
- **Maven** 3.6+ (或使用项目自带的 Maven Wrapper)
