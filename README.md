# 在线学习系统 (onLine)

一个基于Spring Boot + Vue 3的现代化在线学习平台，提供完整的课程管理、学习进度跟踪和互动功能。

## 🚀 项目特色

- **现代化技术栈**: Spring Boot 3.3 + Vue 3 + Element Plus
- **完整功能模块**: 用户管理、课程系统、学习跟踪、问答社区
- **响应式设计**: 支持PC和移动端访问
- **安全认证**: JWT Token认证机制
- **数据库支持**: MySQL 8.0+ 关系型数据库

## 🏗️ 技术架构

### 后端技术
- **Spring Boot 3.3.0** - 核心框架
- **Spring Security** - 安全认证
- **MyBatis-Plus 3.5** - ORM框架
- **JWT** - Token认证
- **MySQL 8.0** - 数据存储

### 前端技术
- **Vue 3.4** - 前端框架
- **Vite 5.0** - 构建工具
- **Element Plus 2.4** - UI组件库
- **Pinia 2.1** - 状态管理
- **Axios** - HTTP客户端

## 📁 项目结构

```
onLine/
├── learning-system-backend/     # 后端服务
│   ├── src/main/java/
│   │   └── com/learning/system/
│   │       ├── common/          # 通用类
│   │       ├── config/          # 配置类
│   │       ├── controller/      # 控制器
│   │       ├── dto/             # 数据传输对象
│   │       ├── entity/          # 实体类
│   │       ├── mapper/          # 数据访问层
│   │       ├── security/        # 安全配置
│   │       ├── service/         # 业务逻辑层
│   │       └── util/            # 工具类
│   └── pom.xml                  # Maven配置
├── learning-system-frontend/    # 前端应用
│   ├── src/
│   │   ├── api/                 # API接口
│   │   ├── components/          # 组件
│   │   ├── router/              # 路由配置
│   │   ├── stores/              # 状态管理
│   │   ├── utils/               # 工具函数
│   │   ├── views/               # 页面视图
│   │   ├── App.vue              # 根组件
│   │   └── main.js              # 入口文件
│   ├── package.json             # npm配置
│   └── vite.config.js           # Vite配置
├── learning_system_init.sql     # 数据库初始化脚本
└── README.md                    # 项目说明
```

## 🛠️ 快速开始

### 环境要求
- JDK 17+
- Node.js 16+
- MySQL 8.0+
- Maven 3.8+

### 数据库初始化
```sql
-- 创建数据库
CREATE DATABASE learning_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 执行初始化脚本
mysql -u root -p learning_system < learning_system_init.sql
```

### 后端启动
```bash
cd learning-system-backend
mvn clean install
mvn spring-boot:run
```

### 前端启动
```bash
cd learning-system-frontend
npm install
npm run dev
```

## 👥 测试账户

| 角色 | 用户名 | 密码 | 权限 |
|------|--------|------|------|
| 管理员 | admin | 123456 | 全部权限 |
| 教师 | teacher1 | 123456 | 课程管理 |
| 学生 | student1 | 123456 | 学习权限 |
| 学生 | student2 | 123456 | 学习权限 |

## 📚 核心功能

### 用户系统
- ✅ 用户注册/登录
- ✅ JWT Token认证
- ✅ 角色权限控制
- ✅ 个人信息管理

### 课程系统
- ✅ 课程发布与管理
- ✅ 课程分类体系
- ✅ 章节课时结构
- ✅ 课程搜索筛选

### 学习功能
- ✅ 视频播放支持
- ✅ 学习进度跟踪
- ✅ 笔记记录功能
- ✅ 课程评价系统

### 社区互动
- ✅ 问答讨论区
- ✅ 课程评价
- ✅ 学习社区

## 🚀 部署说明

### 生产环境部署
1. 构建前端：`npm run build`
2. 打包后端：`mvn clean package`
3. 配置生产环境参数
4. 部署到服务器

### Docker部署 (推荐)
```bash
# 构建镜像
docker-compose build

# 启动服务
docker-compose up -d
```

## 📖 API文档

主要API端点：
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册
- `GET /api/courses` - 课程列表
- `GET /api/courses/{id}` - 课程详情

## 🤝 贡献指南

1. Fork 项目
2. 创建功能分支
3. 提交更改
4. 发起 Pull Request

## 📄 许可证

MIT License

## 📞 联系方式

如有问题或建议，请提交 Issue 或联系项目维护者。