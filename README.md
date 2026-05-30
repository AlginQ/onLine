# 在线学习系统 onLine

onLine 是一个基于 Spring Boot 3 和 Vue 3 的在线学习系统，围绕课程发布、课程学习、学习进度跟踪、问答互动和用户权限管理等场景展开。项目希望解决传统学习资源分散、学习过程难追踪、师生互动不够集中等问题，让课程管理和在线学习都能在一个更清晰的系统里完成。

这个项目不只是把页面和接口拼在一起，而是尽量按照一个完整系统的思路来组织：前端负责清楚地呈现学习流程，后端负责稳定地处理业务数据，数据库保存用户、课程、章节、学习记录等核心信息。整体功能已经形成闭环，适合作为课程设计、毕业设计或在线教育平台原型继续扩展。

## 项目特点

- **完整的学习业务流程**：覆盖用户登录、课程浏览、课程管理、章节学习、进度记录、笔记评价和问答讨论等核心环节。
- **清晰的前后端分离结构**：后端提供 REST API，前端通过 Axios 调用接口，开发和维护边界比较明确。
- **角色权限设计**：系统包含管理员、教师和学生等角色，不同用户承担不同的操作任务。
- **现代化技术栈**：后端使用 Spring Boot、Spring Security、MyBatis-Plus 和 JWT，前端使用 Vue 3、Vite、Pinia 和 Element Plus。
- **可继续迭代的项目结构**：当前功能已经能支撑基础使用，后续可以继续补充数据统计、推荐算法、资源审核和部署自动化。

## 技术栈

### 后端

- Spring Boot 3.3.0
- Spring Security
- MyBatis-Plus 3.5
- JWT
- MySQL 8.0+
- Maven

### 前端

- Vue 3.4
- Vite 5.0
- Element Plus 2.4
- Pinia 2.1
- Axios

## 系统角色

| 角色 | 主要能力 |
| --- | --- |
| 管理员 | 用户管理、课程管理、系统基础数据维护 |
| 教师 | 发布课程、维护章节内容、参与课程问答 |
| 学生 | 浏览课程、学习章节、记录进度、发表笔记和评价 |

## 核心功能

### 用户与认证

- 用户注册与登录
- JWT Token 认证
- 角色权限控制
- 个人信息维护

### 课程管理

- 课程发布与编辑
- 课程分类管理
- 章节和课时结构维护
- 课程搜索与筛选

### 学习功能

- 课程详情查看
- 视频学习支持
- 学习进度跟踪
- 学习笔记记录
- 课程评价

### 互动功能

- 课程问答讨论
- 学习社区互动
- 评价与反馈管理

## 项目结构

```text
onLine/
├── learning-system-backend/       # 后端服务
│   ├── src/main/java/
│   │   └── com/learning/system/
│   │       ├── common/            # 通用返回、异常等公共类
│   │       ├── config/            # 项目配置
│   │       ├── controller/        # 接口控制器
│   │       ├── dto/               # 数据传输对象
│   │       ├── entity/            # 数据实体
│   │       ├── mapper/            # 数据访问层
│   │       ├── security/          # 安全认证相关配置
│   │       ├── service/           # 业务逻辑层
│   │       └── util/              # 工具类
│   └── pom.xml
├── learning-system-frontend/      # 前端应用
│   ├── src/
│   │   ├── api/                   # 接口请求封装
│   │   ├── components/            # 公共组件
│   │   ├── router/                # 路由配置
│   │   ├── stores/                # 状态管理
│   │   ├── utils/                 # 工具函数
│   │   ├── views/                 # 页面视图
│   │   ├── App.vue
│   │   └── main.js
│   ├── package.json
│   └── vite.config.js
├── learning_system_init.sql       # 数据库初始化脚本
└── README.md
```

## 快速开始

### 环境要求

- JDK 17+
- Node.js 16+
- MySQL 8.0+
- Maven 3.8+

### 克隆项目

```bash
git clone https://github.com/AlginQ/onLine.git
cd onLine
```

### 初始化数据库

```sql
CREATE DATABASE learning_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

然后执行项目中的初始化脚本：

```bash
mysql -u root -p learning_system < learning_system_init.sql
```

### 启动后端

```bash
cd learning-system-backend
mvn clean install
mvn spring-boot:run
```

后端服务默认运行在本地配置端口，请以 `application.yml` 或 `application.properties` 中的实际配置为准。

### 启动前端

```bash
cd learning-system-frontend
npm install
npm run dev
```

启动成功后，根据终端提示访问前端页面，通常为：

```text
http://localhost:5173
```

## 测试账号

| 角色 | 用户名 | 密码 | 权限 |
| --- | --- | --- | --- |
| 管理员 | admin | 123456 | 全部权限 |
| 教师 | teacher1 | 123456 | 课程管理 |
| 学生 | student1 | 123456 | 学习权限 |
| 学生 | student2 | 123456 | 学习权限 |

## API 示例

| 方法 | 地址 | 说明 |
| --- | --- | --- |
| POST | `/api/auth/login` | 用户登录 |
| POST | `/api/auth/register` | 用户注册 |
| GET | `/api/courses` | 获取课程列表 |
| GET | `/api/courses/{id}` | 获取课程详情 |

## 部署说明

### 常规部署

1. 修改后端生产环境配置，例如数据库连接、JWT 密钥和文件访问路径。
2. 构建前端静态资源：

   ```bash
   cd learning-system-frontend
   npm run build
   ```

3. 打包后端服务：

   ```bash
   cd learning-system-backend
   mvn clean package
   ```

4. 将前端构建产物和后端 jar 包部署到服务器。

### Docker 部署

如果项目中已配置 Docker Compose，可以使用：

```bash
docker-compose build
docker-compose up -d
```

## 实现效果

目前系统已经完成在线学习平台的主要功能搭建，管理员、教师和学生三类角色可以围绕课程进行基本操作。课程从创建、展示到学习记录已经形成比较完整的流程，系统也能通过权限控制和接口认证保证不同用户只访问自己应该访问的功能。

从使用体验上看，系统页面结构比较直观，适合完成日常学习和课程管理任务；从后端实现上看，分层结构清楚，接口、业务逻辑和数据访问之间职责相对明确，后续维护时不需要从一团代码里重新理清关系。

它仍然有可以继续打磨的地方，比如更细致的数据统计、更完善的异常处理、更丰富的课程资源类型，以及更接近生产环境的部署流程。但作为一个在线学习系统原型，它已经具备了完整项目应有的基础形态。

## 后续展望

- **学习数据可视化**：增加学习时长、课程完成率、活跃度等统计图表，让教师和管理员更直观看到学习情况。
- **课程推荐能力**：根据学生学习记录、课程分类和评价数据，为用户推荐更合适的课程。
- **资源管理优化**：支持更多课程资源类型，例如课件、附件、作业和测验。
- **消息通知机制**：加入课程更新、问答回复、学习提醒等通知功能。
- **权限体系细化**：进一步拆分菜单权限、接口权限和数据权限，提高系统安全性。
- **自动化测试与部署**：补充单元测试、接口测试和 CI/CD 流程，让后续迭代更稳。

## 项目总结

onLine 的意义不只是完成一个在线学习系统，更重要的是把一个真实平台需要考虑的内容串起来：谁来使用、怎么学习、课程如何管理、数据如何保存、权限如何限制，以及系统将来怎样继续长大。

项目已经完成了从需求到功能实现的主要过程，既能展示前后端分离开发的完整链路，也能作为后续研究和改进的基础。它还有提升空间，但已经不是一个零散练习，而是一个可以被阅读、运行和继续维护的完整项目。

## 许可证

本项目采用 MIT License。具体内容可根据仓库中的许可证文件为准。