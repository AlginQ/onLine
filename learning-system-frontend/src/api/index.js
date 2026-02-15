import request from '@/utils/request'

// 用户相关API
export const userApi = {
  // 登录
  login: (data) => request.post('/auth/login', data),
  
  // 注册
  register: (data) => request.post('/auth/register', data),
  
  // 获取用户信息
  getInfo: () => request.get('/auth/info')
}

// 课程相关API
export const courseApi = {
  // 获取课程列表
  getList: (params) => request.get('/courses', { params }),
  
  // 获取课程详情
  getDetail: (id) => request.get(`/courses/${id}`),
  
  // 获取推荐课程
  getRecommended: () => request.get('/courses/recommended'),
  
  // 创建课程
  create: (data) => request.post('/courses', data),
  
  // 更新课程
  update: (id, data) => request.put(`/courses/${id}`, data),
  
  // 删除课程
  delete: (id) => request.delete(`/courses/${id}`)
}