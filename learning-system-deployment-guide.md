# 在线学习系统测试和部署指南

## 系统测试

### 后端测试

#### 1. 环境准备
```bash
# 确保安装了以下软件
- Java 17+
- MySQL 8.0+
- Maven 3.8+
- Node.js 16+ (用于前端测试)
```

#### 2. 数据库初始化
```sql
-- 执行数据库脚本
mysql -u root -p < online_learning_system.sql

-- 插入测试数据
INSERT INTO `user` (`username`, `password`, `email`, `nickname`, `role`) VALUES 
('testuser', '$2a$10$rVYRRuGyH5lW5z3z7H7.8OaB9V8K1R9K9V8K1R9K9V8K1R9K9V8K.', 'test@example.com', '测试用户', 'STUDENT'),
('teacher1', '$2a$10$rVYRRuGyH5lW5z3z7H7.8OaB9V8K1R9K9V8K1R9K9V8K1R9K9V8K.', 'teacher1@example.com', '张老师', 'TEACHER');
```

#### 3. 后端启动测试
```bash
# 进入后端项目目录
cd learning-system-backend

# 编译项目
mvn clean compile

# 运行测试
mvn test

# 启动应用
mvn spring-boot:run
```

#### 4. API接口测试
使用Postman或curl测试API：

```bash
# 用户注册
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newuser",
    "email": "newuser@example.com",
    "password": "123456",
    "confirmPassword": "123456",
    "nickname": "新用户"
  }'

# 用户登录
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "123456"
  }'

# 获取课程列表
curl -X GET http://localhost:8080/api/courses

# 获取推荐课程
curl -X GET http://localhost:8080/api/courses/recommended
```

### 前端测试

#### 1. 环境准备
```bash
# 进入前端项目目录
cd learning-system-frontend

# 安装依赖
npm install

# 开发模式启动
npm run dev
```

#### 2. 功能测试要点
- [ ] 用户注册功能
- [ ] 用户登录功能
- [ ] 首页展示
- [ ] 课程列表展示
- [ ] 课程详情查看
- [ ] JWT认证流程
- [ ] 路由权限控制

## 部署配置

### 生产环境部署

#### 后端部署
```bash
# 1. 构建生产包
cd learning-system-backend
mvn clean package -DskipTests

# 2. 运行生产环境
java -jar target/learning-system-backend-1.0.0.jar --spring.profiles.active=prod
```

#### 前端部署
```bash
# 1. 构建生产版本
cd learning-system-frontend
npm run build

# 2. 部署到Nginx
sudo cp -r dist/* /var/www/html/

# 3. Nginx配置示例
server {
    listen 80;
    server_name your-domain.com;
    
    location / {
        root /var/www/html;
        try_files $uri $uri/ /index.html;
    }
    
    location /api/ {
        proxy_pass http://localhost:8080/api/;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

### Docker部署（可选）

#### docker-compose.yml
```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    container_name: learning-mysql
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: learning_system
    ports:
      - "3306:3306"
    volumes:
      - ./mysql/data:/var/lib/mysql
      - ./online_learning_system.sql:/docker-entrypoint-initdb.d/init.sql

  backend:
    build: ./learning-system-backend
    container_name: learning-backend
    ports:
      - "8080:8080"
    depends_on:
      - mysql
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/learning_system

  frontend:
    build: ./learning-system-frontend
    container_name: learning-frontend
    ports:
      - "80:80"
    depends_on:
      - backend
```

## 性能优化建议

### 后端优化
1. **数据库优化**
   - 添加适当的索引
   - 使用连接池优化
   - 合理设计数据库表结构

2. **缓存策略**
   - Redis缓存热门课程
   - 用户会话缓存
   - API响应缓存

3. **异步处理**
   - 文件上传异步处理
   - 邮件发送异步处理
   - 日志记录异步处理

### 前端优化
1. **打包优化**
   - 代码分割
   - 懒加载路由组件
   - 图片压缩和CDN加速

2. **用户体验**
   - 加载状态提示
   - 错误边界处理
   - 响应式设计适配

## 监控和日志

### 日志配置
```yaml
# application-prod.yml
logging:
  level:
    com.learning.system: INFO
    org.springframework.security: WARN
  file:
    name: logs/learning-system.log
  pattern:
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
```

### 健康检查端点
```bash
# 应用健康检查
curl http://localhost:8080/actuator/health

# 应用信息
curl http://localhost:8080/actuator/info
```

## 故障排除

### 常见问题

1. **数据库连接失败**
   - 检查MySQL服务是否启动
   - 验证数据库连接配置
   - 确认数据库用户权限

2. **JWT认证失败**
   - 检查JWT密钥配置
   - 验证令牌格式和有效期
   - 确认跨域配置

3. **前端白屏问题**
   - 检查浏览器控制台错误
   - 验证API代理配置
   - 确认静态资源加载

4. **性能问题**
   - 使用监控工具分析瓶颈
   - 优化数据库查询
   - 添加适当的缓存机制

### 调试技巧
```bash
# 后端调试模式
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=5005"

# 前端调试
npm run dev -- --debug

# 数据库慢查询日志
SET GLOBAL slow_query_log = 'ON';
SET GLOBAL long_query_time = 2;
```