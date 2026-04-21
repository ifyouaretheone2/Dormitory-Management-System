# 寝室管理系统（Vue3 + Spring Boot）

一个小体量的示例项目，使用 Vue3 作为前端、Spring Boot 作为后端，使用内存集合存储数据，不依赖数据库。

## 功能

- 寝室管理：新增、删除、列表
- 学生管理：新增、删除、列表
- 报修管理：新增、状态更新、列表

## 技术栈

- 前端：Vue 3 + Vite
- 后端：Spring Boot（REST API）
- 数据存储：Java 内存 `List`（应用重启后数据会重置）

## 目录结构

- `frontend`：Vue3 前端
- `backend`：Spring Boot 后端

## 运行方式

### 1) 启动后端

```bash
cd backend
mvn spring-boot:run
```

默认端口：`8080`

### 2) 启动前端

```bash
cd frontend
npm install
npm run dev
```

默认地址：`http://localhost:5173`

## API 简要

- `GET /api/dormitories`：寝室列表
- `POST /api/dormitories`：新增寝室
- `DELETE /api/dormitories/{id}`：删除寝室
- `GET /api/students`：学生列表
- `POST /api/students`：新增学生
- `DELETE /api/students/{id}`：删除学生
- `GET /api/repairs`：报修列表
- `POST /api/repairs`：新增报修
- `PATCH /api/repairs/{id}`：更新报修状态
