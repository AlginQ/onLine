// 测试API连接
fetch('http://localhost:8080/api/health')
  .then(response => response.json())
  .then(data => {
    console.log('API测试成功:', data);
  })
  .catch(error => {
    console.error('API测试失败:', error);
  });

// 测试登录接口
fetch('http://localhost:8080/api/auth/login', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    username: 'student1',
    password: '123456'
  })
})
  .then(response => response.json())
  .then(data => {
    console.log('登录测试结果:', data);
  })
  .catch(error => {
    console.error('登录测试失败:', error);
  });