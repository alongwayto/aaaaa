# 智能校园设备管理系统（Spring Boot + Vue3）

本项目实现了基于 **Spring Boot 2.7 + Vue3 + Element Plus + MySQL 8** 的智能校园设备管理系统，覆盖毕业设计要求中的主要模块：
- 设备信息管理
- 状态监控与异常预警
- 故障上报/派单/处理/归档
- 数据分析与可视化
- 系统管理（账号、权限、日志、备份恢复）
- AI 助手功能
- 用户个人信息管理

---

## 1. 技术架构

### 后端（`/backend`）
- Spring Boot 2.7.18
- Spring Security + JWT（角色：管理员/维护员/普通用户）
- Spring Data JPA（分层：Controller / Service / Repository / Entity）
- MySQL 8
- OpenCSV（设备导入导出）
- SpringDoc Swagger（接口文档）
- 全局异常处理、参数校验、事务管理、定时归档

### 前端（`/frontend`）
- Vue 3 + Vite
- Element Plus
- Axios（请求拦截与统一错误处理）
- ECharts（趋势图、饼图）
- Vue Router + Pinia
- 响应式布局（PC/平板可用）

---

## 2. 功能清单

### 2.1 设备信息管理
- 设备新增、编辑、删除、查询
- 分类、标签、位置关联
- 设备 CSV 批量导入/导出

### 2.2 状态监控
- 设备总数/在线/离线/告警看板
- 设备运行负载趋势图（ECharts）

### 2.3 故障管理
- 普通用户故障上报
- 管理员/维护员处理（派单、状态流转、结果归档）
- 定时任务自动归档历史故障

### 2.4 数据分析
- 设备使用率统计
- 维护成本统计
- 故障高频类型饼图

### 2.5 系统管理
- 用户账号管理、角色分配
- 关键操作日志（登录外写操作）
- 备份与恢复（JSON 快照）

### 2.6 AI 功能
- `/api/ai/assistant` 智能运维建议
- 根据问题关键词给出风险、效率、巡检策略建议

### 2.7 个人信息
- 个人信息查询与修改（姓名、邮箱、手机号、头像）

---

## 3. 快速启动

## 3.1 环境要求
- JDK 11+
- Maven 3.8+
- Node.js 18+
- MySQL 8.0+

### 3.2 数据库准备
```sql
CREATE DATABASE campus_device DEFAULT CHARACTER SET utf8mb4;
```

### 3.3 启动后端
```bash
cd /home/runner/work/aaaaa/aaaaa/backend
mvn spring-boot:run
```

默认端口：`8080`

Swagger 文档：`http://localhost:8080/swagger-ui.html`

### 3.4 启动前端
```bash
cd /home/runner/work/aaaaa/aaaaa/frontend
npm install
npm run dev
```

默认地址：`http://localhost:5173`

---

## 4. 默认账号
系统首次启动自动初始化：
- 管理员：admin / `Admin@123`
- 维护员：maintainer / `Maintainer@123`

---

## 5. 主要接口示例
- 认证：`POST /api/auth/login`
- 设备：`GET/POST/PUT/DELETE /api/devices`
- 故障：`GET/POST /api/faults`、`PUT /api/faults/{id}/process`
- 监控：`GET /api/monitor/overview`、`GET /api/monitor/trend`
- 分析：`/api/analytics/*`
- 个人中心：`GET/PUT /api/profile/me`
- AI：`POST /api/ai/assistant`
- 系统：`POST /api/system/backup`、`POST /api/system/restore`、`GET /api/system/logs`

---

## 6. 用户使用指南

### 6.1 登录
1. 打开系统首页，输入账号密码登录。
2. 登录成功后进入监控看板。

### 6.2 设备管理
1. 进入“设备管理”页面。
2. 点击“新增设备”录入基础信息。
3. 可通过导出按钮下载设备 CSV。
4. 管理员/维护员可进行设备维护操作。

### 6.3 状态监控
1. 在“监控看板”查看在线率、告警数量。
2. 查看趋势图判断设备运行波动。

### 6.4 故障处理流程
1. 普通用户在“故障管理”上报故障。
2. 管理员/维护员进行派单与状态更新（受理、处理中、已解决）。
3. 结果自动记录，可进入归档流程。

### 6.5 报表统计
1. 进入“报表统计”查看使用率、维护成本。
2. 通过故障饼图识别高频故障类型。

### 6.6 AI 助手
1. 进入“AI助手”输入问题（如“如何降低故障风险”）。
2. 获取智能运维建议用于优化巡检与派单。

### 6.7 个人中心
1. 打开“个人中心”查看个人资料。
2. 修改姓名、邮箱、电话后点击保存。

### 6.8 系统管理（管理员）
1. 在“系统管理”执行数据备份。
2. 输入备份文件名进行恢复。
3. 查看操作日志审计关键行为。

---

## 7. 部署说明

### Linux/Windows 通用
1. 配置 MySQL 连接环境变量：
   - `DB_URL`
   - `DB_USER`
   - `DB_PASSWORD`
2. 后端打包：
```bash
cd /home/runner/work/aaaaa/aaaaa/backend
mvn clean package
java -jar target/device-management-1.0.0.jar
```
3. 前端构建：
```bash
cd /home/runner/work/aaaaa/aaaaa/frontend
npm run build
```
4. 将 `frontend/dist` 部署到 Nginx/静态服务器，反向代理 `/api` 到后端。

