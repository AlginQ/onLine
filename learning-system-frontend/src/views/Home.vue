<template>
  <div class="home">
    <!-- 头部导航 -->
    <el-header class="header">
      <div class="header-content">
        <div class="logo">在线学习平台</div>
        <div class="nav">
          <el-menu mode="horizontal" :default-active="activeIndex" @select="handleSelect">
            <el-menu-item index="/">首页</el-menu-item>
            <el-menu-item index="/courses">课程</el-menu-item>
          </el-menu>
        </div>
        <div class="user-actions">
          <template v-if="userStore.token">
            <el-dropdown @command="handleUserCommand">
              <span class="el-dropdown-link">
                {{ userStore.userInfo?.nickname || '用户中心' }}
                <el-icon class="el-icon--right">
                  <arrow-down />
                </el-icon>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="profile">个人中心</el-dropdown-item>
                  <el-dropdown-item command="logout">退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
          <template v-else>
            <el-button link @click="$router.push('/login')">登录</el-button>
            <el-button type="primary" @click="$router.push('/register')">注册</el-button>
          </template>
        </div>
      </div>
    </el-header>

    <!-- 主要内容区域 -->
    <el-main class="main">
      <!-- Banner区域 -->
      <div class="banner">
        <h1>开启您的学习之旅</h1>
        <p>海量优质课程，助您技能提升</p>
        <el-button type="primary" size="large" @click="$router.push('/courses')">
          开始学习
        </el-button>
      </div>

      <!-- 推荐课程 -->
      <div class="section">
        <h2>推荐课程</h2>
        <el-row :gutter="20">
          <el-col :span="6" v-for="course in recommendedCourses" :key="course.id">
            <el-card class="course-card" @click="goToCourse(course.id)">
              <template #header>
                <div class="card-header">
                  <span>{{ course.title }}</span>
                </div>
              </template>
              <div class="course-info">
                <p class="teacher">讲师：{{ course.teacherName }}</p>
                <p class="students">学习人数：{{ course.studentCount }}</p>
                <p class="price">
                  <span v-if="course.price > 0">¥{{ course.price }}</span>
                  <span v-else class="free">免费</span>
                </p>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </el-main>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { courseApi } from '@/api'
import { ArrowDown } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()
const activeIndex = ref('/')
const recommendedCourses = ref([])

onMounted(async () => {
  try {
    const res = await courseApi.getRecommended()
    if (res.code === 200) {
      recommendedCourses.value = res.data.slice(0, 4) // 只显示前4个
    }
  } catch (error) {
    console.error('获取推荐课程失败:', error)
  }
})

const handleSelect = (index) => {
  router.push(index)
}

const handleUserCommand = (command) => {
  if (command === 'profile') {
    router.push('/profile')
  } else if (command === 'logout') {
    userStore.logout()
    router.push('/')
  }
}

const goToCourse = (id) => {
  router.push(`/course/${id}`)
}
</script>

<style scoped>
.home {
  min-height: 100vh;
}

.header {
  background-color: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 0;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.logo {
  font-size: 24px;
  font-weight: bold;
  color: #409eff;
}

.nav {
  flex: 1;
  margin: 0 50px;
}

.user-actions {
  display: flex;
  align-items: center;
  gap: 15px;
}

.el-dropdown-link {
  cursor: pointer;
  color: #409eff;
  display: flex;
  align-items: center;
}

.main {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.banner {
  text-align: center;
  padding: 80px 0;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 10px;
  margin-bottom: 40px;
  color: white;
}

.banner h1 {
  font-size: 48px;
  margin-bottom: 20px;
}

.banner p {
  font-size: 20px;
  margin-bottom: 30px;
}

.section {
  margin-bottom: 40px;
}

.section h2 {
  font-size: 28px;
  margin-bottom: 20px;
  text-align: center;
}

.course-card {
  cursor: pointer;
  transition: transform 0.3s;
}

.course-card:hover {
  transform: translateY(-5px);
}

.card-header {
  font-weight: bold;
  font-size: 16px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.course-info {
  font-size: 14px;
}

.teacher {
  color: #666;
  margin-bottom: 10px;
}

.students {
  color: #999;
  margin-bottom: 10px;
}

.price {
  font-size: 18px;
  font-weight: bold;
  color: #f56c6c;
}

.free {
  color: #67c23a;
}
</style>