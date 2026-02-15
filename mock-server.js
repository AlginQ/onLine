const express = require('express');
const cors = require('cors');
const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');

const app = express();
const PORT = 8080;
const JWT_SECRET = 'learning-system-secret-key-2026-alginq';

// 中间件
app.use(cors());
app.use(express.json());

// Mock数据
const users = [
  {
    id: 1,
    username: 'admin',
    password: '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', // 123456
    email: 'admin@example.com',
    nickname: '管理员',
    role: 'ADMIN',
    status: 1
  },
  {
    id: 2,
    username: 'teacher1',
    password: '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', // 123456
    email: 'teacher1@example.com',
    nickname: '张老师',
    role: 'TEACHER',
    status: 1
  },
  {
    id: 3,
    username: 'student1',
    password: '$2a$10$8K1p/a0dhrxiowP.dnkgNORTWgdEDHn5L2/xjpEWuC.QQv4rKO9jO', // 123456
    email: 'student1@example.com',
    nickname: '小明',
    role: 'STUDENT',
    status: 1
  }
];

const courses = [
  {
    id: 1,
    title: 'Vue.js从入门到精通',
    subtitle: '全面掌握Vue.js核心概念与实战技巧',
    description: '本课程带你从零开始学习Vue.js，涵盖基础语法、组件化开发、状态管理等核心内容',
    coverImage: 'https://example.com/vue-cover.jpg',
    categoryId: 1,
    teacherId: 2,
    price: 299.00,
    originPrice: 399.00,
    difficulty: 2,
    duration: 1200,
    lessonCount: 30,
    studentCount: 156,
    status: 1,
    isFeatured: 1,
    teacherName: '张老师'
  },
  {
    id: 2,
    title: 'Spring Boot企业级开发',
    subtitle: '构建现代化Java Web应用的最佳实践',
    description: '深入学习Spring Boot框架，掌握企业级应用开发的核心技术',
    coverImage: 'https://example.com/spring-cover.jpg',
    categoryId: 2,
    teacherId: 2,
    price: 399.00,
    difficulty: 3,
    duration: 1500,
    lessonCount: 40,
    studentCount: 89,
    status: 1,
    isFeatured: 1,
    teacherName: '张老师'
  }
];

// 认证中间件
const authenticateToken = (req, res, next) => {
  const authHeader = req.headers['authorization'];
  const token = authHeader && authHeader.split(' ')[1];

  if (!token) {
    return res.status(401).json({ code: 401, message: '访问令牌缺失' });
  }

  jwt.verify(token, JWT_SECRET, (err, user) => {
    if (err) {
      return res.status(403).json({ code: 403, message: '令牌无效' });
    }
    req.user = user;
    next();
  });
};

// 登录接口
app.post('/api/auth/login', async (req, res) => {
  try {
    const { username, password } = req.body;
    
    // 查找用户
    const user = users.find(u => u.username === username || u.email === username);
    if (!user) {
      return res.status(401).json({ code: 401, message: '用户名或密码错误' });
    }

    // 验证密码
    const isValidPassword = await bcrypt.compare(password, user.password);
    if (!isValidPassword) {
      return res.status(401).json({ code: 401, message: '用户名或密码错误' });
    }

    // 生成JWT令牌
    const token = jwt.sign(
      { userId: user.id, username: user.username, role: user.role },
      JWT_SECRET,
      { expiresIn: '24h' }
    );

    res.json({
      code: 200,
      message: '登录成功',
      data: {
        token: token,
        tokenType: 'Bearer'
      }
    });
  } catch (error) {
    res.status(500).json({ code: 500, message: '服务器内部错误' });
  }
});

// 注册接口
app.post('/api/auth/register', async (req, res) => {
  try {
    const { username, email, password, role = 'STUDENT' } = req.body;
    
    // 检查用户名是否已存在
    if (users.find(u => u.username === username)) {
      return res.status(400).json({ code: 400, message: '用户名已存在' });
    }
    
    // 检查邮箱是否已存在
    if (users.find(u => u.email === email)) {
      return res.status(400).json({ code: 400, message: '邮箱已被注册' });
    }

    // 加密密码
    const hashedPassword = await bcrypt.hash(password, 10);
    
    // 创建新用户
    const newUser = {
      id: users.length + 1,
      username,
      email,
      password: hashedPassword,
      nickname: username,
      role,
      status: 1
    };
    
    users.push(newUser);
    
    res.json({
      code: 200,
      message: '注册成功',
      data: null
    });
  } catch (error) {
    res.status(500).json({ code: 500, message: '服务器内部错误' });
  }
});

// 获取当前用户信息
app.get('/api/auth/info', authenticateToken, (req, res) => {
  const user = users.find(u => u.id === req.user.userId);
  if (!user) {
    return res.status(404).json({ code: 404, message: '用户不存在' });
  }
  
  const userInfo = {
    id: user.id,
    username: user.username,
    email: user.email,
    nickname: user.nickname,
    role: user.role,
    avatar: user.avatar
  };
  
  res.json({
    code: 200,
    message: '获取成功',
    data: userInfo
  });
});

// 获取课程列表
app.get('/api/courses', (req, res) => {
  const { page = 1, size = 12, categoryId, difficulty, keyword } = req.query;
  
  let filteredCourses = [...courses];
  
  // 筛选条件
  if (categoryId && categoryId !== '0') {
    filteredCourses = filteredCourses.filter(c => c.categoryId == categoryId);
  }
  
  if (difficulty && difficulty !== '0') {
    filteredCourses = filteredCourses.filter(c => c.difficulty == difficulty);
  }
  
  if (keyword) {
    filteredCourses = filteredCourses.filter(c => 
      c.title.includes(keyword) || c.subtitle.includes(keyword)
    );
  }
  
  // 分页
  const startIndex = (page - 1) * size;
  const endIndex = startIndex + parseInt(size);
  const paginatedCourses = filteredCourses.slice(startIndex, endIndex);
  
  res.json({
    code: 200,
    message: '获取成功',
    data: {
      records: paginatedCourses,
      total: filteredCourses.length,
      current: parseInt(page),
      size: parseInt(size)
    }
  });
});

// 获取推荐课程
app.get('/api/courses/recommended', (req, res) => {
  const recommendedCourses = courses.filter(c => c.isFeatured === 1);
  
  res.json({
    code: 200,
    message: '获取成功',
    data: recommendedCourses
  });
});

// 获取课程详情
app.get('/api/courses/:id', (req, res) => {
  const courseId = parseInt(req.params.id);
  const course = courses.find(c => c.id === courseId);
  
  if (!course) {
    return res.status(404).json({ code: 404, message: '课程不存在' });
  }
  
  res.json({
    code: 200,
    message: '获取成功',
    data: course
  });
});

// 健康检查
app.get('/api/health', (req, res) => {
  res.json({
    code: 200,
    message: '服务正常运行',
    data: {
      timestamp: new Date().toISOString(),
      status: 'OK'
    }
  });
});

// 启动服务器
app.listen(PORT, () => {
  console.log(`===========================================`);
  console.log(`在线学习系统Mock后端服务启动成功！`);
  console.log(`访问地址: http://localhost:${PORT}`);
  console.log(`API文档: http://localhost:${PORT}/api/health`);
  console.log(`===========================================`);
});