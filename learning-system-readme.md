# 在线学习系统 - Spring Boot + Vue 全栈项目

## 项目概述

这是一个基于Spring Boot + Vue的现代化在线学习平台，提供完整的在线教育解决方案。

## 技术栈

### 后端 (Spring Boot)
- **框架**: Spring Boot 3.3 + Java 17
- **安全**: Spring Security + JWT
- **ORM**: MyBatis-Plus
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **工具**: Lombok, FastJSON, Apache Commons

### 前端 (Vue 3)
- **框架**: Vue 3 + Composition API
- **UI库**: Element Plus
- **路由**: Vue Router 4
- **状态管理**: Pinia
- **HTTP客户端**: Axios
- **构建工具**: Vite

## 功能特性

### 核心功能模块

#### 1. 用户管理系统
- 用户注册/登录（JWT认证）
- 角色权限控制（学生/教师/管理员）
- 个人信息管理
- 学习记录统计

#### 2. 课程管理系统
- 课程分类管理
- 课程发布与审核
- 课程章节结构
- 课程评价系统

#### 3. 学习功能模块
- 视频在线播放
- 学习进度跟踪
- 笔记功能
- 问答讨论区
- 作业/测验系统

#### 4. 管理后台
- 用户管理
- 课程审核
- 数据统计分析
- 系统配置

## 项目结构

```
learning-system/
├── learning-system-backend/     # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/learning/system/
│   │   │   │   ├── common/      # 通用工具类
│   │   │   │   ├── config/      # 配置类
│   │   │   │   ├── controller/  # 控制器
│   │   │   │   ├── dto/         # 数据传输对象
│   │   │   │   ├── entity/      # 实体类
│   │   │   │   ├── exception/   # 异常处理
│   │   │   │   ├── mapper/      # Mapper接口
│   │   │   │   ├── security/    # 安全配置
│   │   │   │   ├── service/     # 业务服务
│   │   │   │   └── util/        # 工具类
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── README.md
│
├── learning-system-frontend/    # 前端项目
│   ├── src/
│   │   ├── assets/              # 静态资源
│   │   ├── components/          # 组件
│   │   ├── views/               # 页面视图
│   │   ├── router/              # 路由配置
│   │   ├── store/               # 状态管理
│   │   ├── utils/               # 工具函数
│   │   └── App.vue
│   ├── package.json
│   └── vite.config.js
│
└── online_learning_system.sql   # 数据库脚本
```

## 快速开始

### 后端启动步骤

1. **环境准备**
   - Java 17+
   - MySQL 8.0+
   - Redis 6.0+
   - Maven 3.8+

2. **数据库初始化**
   ```sql
   # 执行数据库脚本
   mysql -u root -p < online_learning_system.sql
   ```

3. **配置修改**
   ```yaml
   # 修改 application.yml 中的数据库连接信息
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/learning_system
       username: your_username
       password: your_password
   ```

4. **启动项目**
   ```bash
   cd learning-system-backend
   mvn spring-boot:run
   ```

### 前端启动步骤

1. **环境准备**
   - Node.js 16+
   - npm 8+

2. **安装依赖**
   ```bash
   cd learning-system-frontend
   npm install
   ```

3. **启动开发服务器**
   ```bash
   npm run dev
   ```

## API文档

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册
- `GET /api/auth/info` - 获取用户信息

### 课程接口
- `GET /api/courses` - 获取课程列表
- `GET /api/courses/{id}` - 获取课程详情
- `POST /api/courses` - 创建课程（教师）
- `PUT /api/courses/{id}` - 更新课程（教师）

### 学习接口
- `POST /api/study/progress` - 更新学习进度
- `GET /api/study/progress/{courseId}` - 获取学习进度
- `POST /api/notes` - 创建笔记
- `GET /api/notes/{courseId}` - 获取课程笔记

## 部署说明

### 生产环境部署

#### 后端部署
```bash
# 构建jar包
mvn clean package -DskipTests

# 运行
java -jar target/learning-system-backend-1.0.0.jar
```

#### 前端部署
```bash
# 构建生产版本
npm run build

# 部署到nginx
cp -r dist/* /var/www/html/
```

## 开发规范

### 后端规范
- 使用Lombok减少样板代码
- 统一异常处理和返回格式
- 遵循RESTful API设计原则
- 代码注释使用中文

### 前端规范
- 组件化开发
- 使用Composition API
- 统一状态管理模式
- 响应式设计

## 项目维护

### 版本控制
- 主分支：main
- 开发分支：develop
- 功能分支：feature/*

### 代码质量
- 后端：CheckStyle + SonarQube
- 前端：ESLint + Prettier

## 联系方式

- 开发者：AlginQ
- 邮箱：2770163475@qq.com
- GitHub：https://github.com/AlginQ

---
*该项目持续开发中，欢迎提出建议和贡献代码！*