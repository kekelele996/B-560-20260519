# 学生信息采集系统

> 🎓 高效、便捷的学生信息在线采集与管理平台

一个基于 **Spring Boot + MyBatis-Plus + Vue.js 3** 的全栈学生信息采集系统，支持学生信息的在线填报、管理、审核等功能。

---

## 🎯 项目摘要

### 解决的痛点
- 传统纸质表格采集效率低，易出错
- 数据分散，难以汇总和统计
- 审核流程不透明，信息反馈不及时

### 核心价值
- **数字化采集**：学生在线填报，数据实时入库
- **集中管理**：统一平台管理所有学生信息
- **流程可视**：信息提交、审核状态一目了然
- **高效统计**：数据可视化，快速生成报表

---

## 🏗️ 系统架构

```mermaid
flowchart TB
    subgraph Frontend["前端 (Vue.js 3)"]
        UI[Element Plus UI]
        Router[Vue Router]
        Store[Pinia Store]
        API[Axios API]
    end
    
    subgraph Backend["后端 (Spring Boot)"]
        Controller[REST Controller]
        Service[Business Service]
        Mapper[MyBatis-Plus Mapper]
        Security[JWT Security]
    end
    
    subgraph Database["数据库 (MySQL 8)"]
        User[(sys_user)]
        Student[(student)]
        Template[(info_template)]
        Submission[(info_submission)]
    end
    
    UI --> Router --> Store --> API
    API --> |HTTP/JSON| Controller
    Controller --> Service --> Mapper
    Security --> Controller
    Mapper --> User & Student & Template & Submission
```

---

## 💾 数据库设计

```mermaid
erDiagram
    SYS_USER ||--o{ STUDENT : creates
    SYS_USER ||--o{ INFO_TEMPLATE : creates
    SYS_USER ||--o{ INFO_SUBMISSION : reviews
    
    SYS_USER {
        bigint id PK
        varchar username UK
        varchar password
        varchar nickname
        varchar role
        int status
    }
    
    STUDENT ||--o{ INFO_SUBMISSION : submits
    STUDENT {
        bigint id PK
        varchar student_no UK
        varchar name
        varchar gender
        date birth_date
        varchar id_card UK
        varchar phone
        int status
    }
    
    INFO_TEMPLATE ||--o{ INFO_SUBMISSION : uses
    INFO_TEMPLATE {
        bigint id PK
        varchar name
        text description
        json fields_config
        int status
    }
    
    INFO_SUBMISSION {
        bigint id PK
        bigint template_id FK
        bigint student_id FK
        json submitted_data
        int status
        datetime submitted_at
    }
```

---

## 🛠 技术栈

| 层级 | 技术 | 版本 |
|------|------|------|
| **Frontend** | Vue.js + Element Plus + Pinia | 3.4 / 2.6 / 2.1 |
| **Backend** | Spring Boot + MyBatis-Plus | 3.2 / 3.5 |
| **Database** | MySQL | 8.0 |
| **Security** | JWT (JSON Web Token) | - |
| **Container** | Docker + Docker Compose | - |

---

## 🚀 快速启动 (Docker)

### 前置条件
- 确保已安装 **Docker Desktop** 并正常运行
- 确保端口 **3000、8000、3306** 未被占用

### 启动步骤

# 1. 进入项目根目录

# 2. 启动所有服务
docker compose up --build

# 3. 等待服务启动完成（约2-3分钟）
# 看到以下日志表示启动成功：
# student-collect-backend  | Started StudentCollectApplication
# student-collect-frontend | nginx: start
```

### 停止服务

```bash
docker compose down
```

---

## 🔗 服务地址

| 服务 | 地址 |
|------|------|
| **前端页面** | http://localhost:3000 |
| **后端API** | http://localhost:8000/api |
| **数据库** | localhost:3306 (用户: root / 密码: root123456) |

---

## 🧪 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| **管理员** | admin | admin123 |
| **普通用户** | user | user123 |

---

## 📸 功能介绍

### 1. 登录页面
- 现代化渐变背景设计
- 动画效果增强用户体验
- 提供测试账号快速登录

### 2. 仪表盘
- 数据统计卡片（学生总数、待审核、已通过、已退回）
- 快捷操作入口
- 最近添加的学生列表

### 3. 学生管理
- 学生信息列表（分页、搜索、筛选）
- 新增/编辑学生信息表单
- 学生详情查看
- 删除学生记录

### 4. 模板管理
- 信息采集模板列表
- 创建/编辑模板
- 启用/停用模板状态切换

### 5. 提交记录
- 查看所有提交记录
- 审核通过/退回操作
- 查看提交详情

---

## 📁 项目结构

```
学生信息采集/
├── README.md                    # 项目说明文档
├── docker-compose.yml           # Docker编排文件
├── db/
│   └── init.sql                 # 数据库初始化脚本
├── backend/                     # 后端项目
│   ├── Dockerfile
│   ├── pom.xml
│   ├── settings.xml             # Maven镜像配置
│   └── src/main/
│       ├── java/com/student/collect/
│       │   ├── StudentCollectApplication.java
│       │   ├── config/          # 配置类
│       │   ├── controller/      # 控制器
│       │   ├── service/         # 服务层
│       │   ├── mapper/          # 数据访问层
│       │   ├── entity/          # 实体类
│       │   ├── dto/             # 数据传输对象
│       │   ├── common/          # 通用类
│       │   ├── exception/       # 异常处理
│       │   └── security/        # JWT安全
│       └── resources/
│           ├── application.yml
│           └── mapper/          # MyBatis XML
└── frontend/                    # 前端项目
    ├── Dockerfile
    ├── nginx.conf
    ├── package.json
    └── src/
        ├── main.js
        ├── App.vue
        ├── router/              # 路由
        ├── stores/              # 状态管理
        ├── api/                 # API封装
        ├── views/               # 页面组件
        └── styles/              # 全局样式
```

---

## 🔧 专业工程实践

### 1. 日志系统
- 使用 SLF4J + Logback 标准日志框架
- 按模块分级输出（INFO/DEBUG/ERROR）
- 日志包含时间戳、线程、级别、类名

### 2. 错误处理
- 全局异常处理器 `GlobalExceptionHandler`
- 统一响应格式 `Result<T>`
- 友好的错误消息反馈

### 3. 数据校验
- 后端：使用 `@Valid` + `@NotBlank`/`@Pattern` 等注解
- 前端：Element Plus 表单校验规则
- 身份证号、手机号等格式校验

### 4. 接口设计
- RESTful 风格 API
- 统一请求/响应结构
- JWT Token 认证

### 5. 生产级特性清单

| 特性 | 状态 |
|------|------|
| 响应式布局 | ✅ |
| 数据持久化 (Docker Volume) | ✅ |
| 模块化架构 | ✅ |
| JWT 安全认证 | ✅ |
| 全局异常处理 | ✅ |
| 表单数据校验 | ✅ |
| API 错误反馈 | ✅ |
| 日志记录 | ✅ |
| 数据库初始化脚本 | ✅ |
| Docker 容器化 | ✅ |

---

## 🐳 Docker 镜像说明

| 服务 | 镜像 | 用途 |
|------|------|------|
| db | mysql:8.0 | 数据库 |
| backend | maven:3.9 + eclipse-temurin:17 | 后端 (多阶段构建) |
| frontend | node:20-alpine + nginx:alpine | 前端 (多阶段构建) |

---

## ❓ 常见问题

### Q: Docker 构建很慢怎么办？
A: 已配置阿里云 Maven 镜像和 npm 淘宝镜像源，首次构建需下载依赖，请耐心等待。

### Q: 数据库连接失败？
A: 确保 MySQL 容器已完全启动（健康检查通过），可查看日志：`docker compose logs db`

### Q: 登录后页面空白？
A: 清除浏览器缓存并刷新，或检查后端日志：`docker compose logs backend`

### Q: 如何重置数据？
A: 执行以下命令删除数据卷并重建：
```bash
docker compose down -v
docker compose up --build
```

---

## 📄 License

MIT License - 仅供学习交流使用
