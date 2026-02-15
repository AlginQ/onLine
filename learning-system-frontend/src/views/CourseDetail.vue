<template>
  <div class="course-detail">
    <!-- 头部导航 -->
    <el-header class="header">
      <div class="header-content">
        <div class="logo" @click="$router.push('/')">在线学习平台</div>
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
                <el-icon class="el-icon--right"><arrow-down /></el-icon>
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

    <!-- 课程详情内容 -->
    <el-main class="main" v-loading="loading">
      <div v-if="course" class="course-container">
        <!-- 课程封面和基本信息 -->
        <div class="course-header">
          <el-row :gutter="30">
            <el-col :span="16">
              <div class="course-info">
                <h1 class="course-title">{{ course.title }}</h1>
                <p class="course-subtitle">{{ course.subtitle }}</p>
                <div class="course-meta">
                  <el-tag v-if="course.difficulty === 1">初级</el-tag>
                  <el-tag v-else-if="course.difficulty === 2" type="warning">中级</el-tag>
                  <el-tag v-else type="danger">高级</el-tag>
                  <span class="meta-item">时长: {{ course.duration }}分钟</span>
                  <span class="meta-item">课时: {{ course.lessonCount }}节</span>
                  <span class="meta-item">学习人数: {{ course.studentCount }}</span>
                </div>
                <div class="course-description">
                  <h3>课程介绍</h3>
                  <p>{{ course.description }}</p>
                </div>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="course-sidebar">
                <div class="course-price-card">
                  <div class="price-section">
                    <span v-if="course.price > 0" class="price">¥{{ course.price }}</span>
                    <span v-else class="free">免费</span>
                    <span v-if="course.originPrice && course.price < course.originPrice" class="origin-price">¥{{ course.originPrice }}</span>
                  </div>
                  <el-button 
                    type="primary" 
                    size="large" 
                    class="enroll-btn"
                    @click="enrollCourse"
                    :disabled="isEnrolled"
                  >
                    {{ isEnrolled ? '已加入学习' : '立即学习' }}
                  </el-button>
                </div>
              </div>
            </el-col>
          </el-row>
        </div>

        <!-- 课程大纲 -->
        <div class="course-outline">
          <h2>课程大纲</h2>
          <div class="chapters">
            <el-collapse v-model="activeChapters" accordion>
              <el-collapse-item 
                v-for="chapter in chapters" 
                :key="chapter.id" 
                :name="chapter.id"
              >
                <template #title>
                  <div class="chapter-title">
                    <span>{{ chapter.title }}</span>
                    <span class="chapter-info">{{ chapter.lessons?.length || 0 }}节课时</span>
                  </div>
                </template>
                <div class="lessons">
                  <div 
                    v-for="lesson in chapter.lessons" 
                    :key="lesson.id" 
                    class="lesson-item"
                    @click="playLesson(lesson)"
                  >
                    <el-icon class="play-icon"><VideoPlay /></el-icon>
                    <span class="lesson-title">{{ lesson.title }}</span>
                    <span class="lesson-duration">{{ formatDuration(lesson.duration) }}</span>
                    <el-tag v-if="lesson.freePreview" type="success" size="small">试看</el-tag>
                  </div>
                </div>
              </el-collapse-item>
            </el-collapse>
          </div>
        </div>
      </div>
    </el-main>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'
import { ArrowDown, VideoPlay } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const activeIndex = ref('/courses')
const loading = ref(false)

const courseId = route.params.id
const course = ref(null)
const chapters = ref([])
const activeChapters = ref([])
const isEnrolled = ref(false)

onMounted(async () => {
  await loadCourseDetail()
})

const loadCourseDetail = async () => {
  loading.value = true
  try {
    // 模拟API调用
    setTimeout(() => {
      course.value = {
        id: courseId,
        title: 'Vue.js从入门到精通',
        subtitle: '全面掌握Vue.js核心概念与实战技巧',
        description: '本课程带你从零开始学习Vue.js，涵盖基础语法、组件化开发、状态管理等核心内容。通过大量实战案例，让你真正掌握Vue.js开发技能。',
        coverImage: 'https://example.com/course-cover.jpg',
        price: 299,
        originPrice: 399,
        difficulty: 2,
        duration: 1200,
        lessonCount: 30,
        studentCount: 156,
        teacherName: '张老师'
      }
      
      chapters.value = [
        {
          id: 1,
          title: '第一章：Vue.js基础',
          lessons: [
            { id: 1, title: 'Vue.js简介与环境搭建', duration: 600, freePreview: true },
            { id: 2, title: '模板语法与指令', duration: 800, freePreview: true }
          ]
        },
        {
          id: 2,
          title: '第二章：组件化开发',
          lessons: [
            { id: 3, title: '组件基础', duration: 1200, freePreview: false },
            { id: 4, title: '组件通信', duration: 1000, freePreview: false }
          ]
        }
      ]
      
      loading.value = false
    }, 500)
  } catch (error) {
    console.error('加载课程详情失败:', error)
    loading.value = false
  }
}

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

const enrollCourse = () => {
  if (!userStore.token) {
    router.push('/login')
    return
  }
  
  ElMessage.success('加入学习成功！')
  isEnrolled.value = true
}

const playLesson = (lesson) => {
  if (!userStore.token) {
    router.push('/login')
    return
  }
  
  if (!lesson.freePreview && !isEnrolled.value) {
    ElMessage.warning('请先加入学习后再观看完整内容')
    return
  }
  
  ElMessage.info(`播放课时: ${lesson.title}`)
}

const formatDuration = (seconds) => {
  const minutes = Math.floor(seconds / 60)
  const secs = seconds % 60
  return `${minutes}:${secs.toString().padStart(2, '0')}`
}
</script>

<style scoped>
.course-detail {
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
  cursor: pointer;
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

.course-container {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.course-header {
  padding: 30px;
  border-bottom: 1px solid #eee;
}

.course-info .course-title {
  font-size: 28px;
  color: #333;
  margin: 0 0 15px 0;
}

.course-info .course-subtitle {
  font-size: 16px;
  color: #666;
  margin: 0 0 20px 0;
}

.course-meta {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 20px;
}

.meta-item {
  color: #999;
  font-size: 14px;
}

.course-description h3 {
  font-size: 18px;
  margin: 0 0 10px 0;
  color: #333;
}

.course-description p {
  color: #666;
  line-height: 1.6;
}

.course-sidebar {
  position: sticky;
  top: 20px;
}

.course-price-card {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  text-align: center;
}

.price-section {
  margin-bottom: 20px;
}

.price {
  font-size: 28px;
  font-weight: bold;
  color: #f56c6c;
}

.free {
  font-size: 28px;
  font-weight: bold;
  color: #67c23a;
}

.origin-price {
  font-size: 16px;
  color: #999;
  text-decoration: line-through;
  margin-left: 10px;
}

.enroll-btn {
  width: 100%;
}

.course-outline {
  padding: 30px;
}

.course-outline h2 {
  font-size: 24px;
  margin: 0 0 20px 0;
  color: #333;
}

.chapter-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
}

.chapter-info {
  font-size: 14px;
  color: #999;
}

.lessons {
  padding: 10px 0;
}

.lesson-item {
  display: flex;
  align-items: center;
  padding: 12px 15px;
  cursor: pointer;
  border-radius: 4px;
  transition: background-color 0.3s;
}

.lesson-item:hover {
  background-color: #f5f7fa;
}

.play-icon {
  margin-right: 10px;
  color: #409eff;
}

.lesson-title {
  flex: 1;
  color: #333;
}

.lesson-duration {
  color: #999;
  font-size: 14px;
  margin: 0 10px;
}
</style>