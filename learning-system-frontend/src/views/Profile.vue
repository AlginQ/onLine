<template>
  <div class="profile-page">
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
        </div>
      </div>
    </el-header>

    <!-- 主要内容 -->
    <el-main class="main">
      <el-row :gutter="20">
        <!-- 侧边栏 -->
        <el-col :span="6">
          <div class="sidebar">
            <el-card class="user-card">
              <div class="user-avatar">
                <el-avatar :size="80" :src="userInfo.avatar">
                  {{ userInfo.nickname?.charAt(0) }}
                </el-avatar>
              </div>
              <div class="user-info">
                <h3>{{ userInfo.nickname }}</h3>
                <p class="username">@{{ userInfo.username }}</p>
                <p class="role">{{ getRoleText(userInfo.role) }}</p>
              </div>
            </el-card>

            <el-menu
              :default-active="activeMenu"
              class="side-menu"
              @select="handleMenuSelect"
            >
              <el-menu-item index="profile">
                <el-icon><User /></el-icon>
                <span>个人信息</span>
              </el-menu-item>
              <el-menu-item index="courses">
                <el-icon><Collection /></el-icon>
                <span>我的课程</span>
              </el-menu-item>
              <el-menu-item index="learning">
                <el-icon><Reading /></el-icon>
                <span>学习记录</span>
              </el-menu-item>
              <el-menu-item index="notes">
                <el-icon><Edit /></el-icon>
                <span>我的笔记</span>
              </el-menu-item>
            </el-menu>
          </div>
        </el-col>

        <!-- 主内容区 -->
        <el-col :span="18">
          <div class="content">
            <!-- 个人信息面板 -->
            <div v-if="activeMenu === 'profile'" class="panel">
              <el-card>
                <template #header>
                  <div class="card-header">
                    <span>个人信息</span>
                    <el-button 
                      v-if="!editing" 
                      type="primary" 
                      link 
                      @click="startEdit"
                    >
                      编辑
                    </el-button>
                    <div v-else>
                      <el-button @click="cancelEdit">取消</el-button>
                      <el-button type="primary" @click="saveProfile">保存</el-button>
                    </div>
                  </div>
                </template>
                
                <el-form 
                  :model="editForm" 
                  :rules="rules" 
                  ref="formRef" 
                  label-width="100px"
                  :disabled="!editing"
                >
                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="用户名" prop="username">
                        <el-input v-model="editForm.username" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="昵称" prop="nickname">
                        <el-input v-model="editForm.nickname" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                  
                  <el-row :gutter="20">
                    <el-col :span="12">
                      <el-form-item label="邮箱" prop="email">
                        <el-input v-model="editForm.email" />
                      </el-form-item>
                    </el-col>
                    <el-col :span="12">
                      <el-form-item label="手机号" prop="phone">
                        <el-input v-model="editForm.phone" />
                      </el-form-item>
                    </el-col>
                  </el-row>
                  
                  <el-form-item label="性别">
                    <el-radio-group v-model="editForm.gender">
                      <el-radio :label="0">保密</el-radio>
                      <el-radio :label="1">男</el-radio>
                      <el-radio :label="2">女</el-radio>
                    </el-radio-group>
                  </el-form-item>
                  
                  <el-form-item label="个性签名">
                    <el-input 
                      v-model="editForm.signature" 
                      type="textarea" 
                      :rows="3"
                      placeholder="请输入个性签名"
                    />
                  </el-form-item>
                </el-form>
              </el-card>
            </div>

            <!-- 我的课程面板 -->
            <div v-else-if="activeMenu === 'courses'" class="panel">
              <el-card>
                <template #header>
                  <div class="card-header">
                    <span>我的课程</span>
                  </div>
                </template>
                
                <div class="courses-grid">
                  <el-card 
                    v-for="course in myCourses" 
                    :key="course.id" 
                    class="course-card"
                    @click="goToCourse(course.id)"
                  >
                    <template #header>
                      <img :src="course.coverImage" :alt="course.title" class="course-cover" />
                    </template>
                    <div class="course-info">
                      <h4>{{ course.title }}</h4>
                      <p class="progress">学习进度: {{ course.progress }}%</p>
                      <p class="time">最后学习: {{ course.lastStudyTime }}</p>
                    </div>
                  </el-card>
                </div>
              </el-card>
            </div>

            <!-- 学习记录面板 -->
            <div v-else-if="activeMenu === 'learning'" class="panel">
              <el-card>
                <template #header>
                  <div class="card-header">
                    <span>学习记录</span>
                  </div>
                </template>
                
                <el-table :data="studyRecords" style="width: 100%">
                  <el-table-column prop="courseTitle" label="课程名称" />
                  <el-table-column prop="lessonTitle" label="课时名称" />
                  <el-table-column prop="studyTime" label="学习时长" />
                  <el-table-column prop="lastStudyDate" label="学习时间" />
                  <el-table-column prop="status" label="状态">
                    <template #default="{ row }">
                      <el-tag :type="row.status === '已完成' ? 'success' : 'info'">
                        {{ row.status }}
                      </el-tag>
                    </template>
                  </el-table-column>
                </el-table>
              </el-card>
            </div>

            <!-- 我的笔记面板 -->
            <div v-else-if="activeMenu === 'notes'" class="panel">
              <el-card>
                <template #header>
                  <div class="card-header">
                    <span>我的笔记</span>
                  </div>
                </template>
                
                <div class="notes-list">
                  <div 
                    v-for="note in notes" 
                    :key="note.id" 
                    class="note-item"
                    @click="viewNote(note)"
                  >
                    <h4>{{ note.title }}</h4>
                    <p class="content">{{ note.content }}</p>
                    <div class="note-meta">
                      <span>课程: {{ note.courseTitle }}</span>
                      <span>创建时间: {{ note.createdTime }}</span>
                    </div>
                  </div>
                </div>
              </el-card>
            </div>
          </div>
        </el-col>
      </el-row>
    </el-main>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'
import { 
  User, Collection, Reading, Edit, ArrowDown 
} from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()
const activeIndex = ref('/profile')
const activeMenu = ref('profile')
const editing = ref(false)
const formRef = ref()

const userInfo = ref({
  username: '',
  nickname: '',
  email: '',
  phone: '',
  avatar: '',
  gender: 0,
  signature: '',
  role: 'STUDENT'
})

const editForm = reactive({
  username: '',
  nickname: '',
  email: '',
  phone: '',
  gender: 0,
  signature: ''
})

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ]
}

// 模拟数据
const myCourses = ref([
  {
    id: 1,
    title: 'Vue.js从入门到精通',
    coverImage: 'https://example.com/vue-cover.jpg',
    progress: 75,
    lastStudyTime: '2026-02-14'
  },
  {
    id: 2,
    title: 'Spring Boot企业级开发',
    coverImage: 'https://example.com/spring-cover.jpg',
    progress: 45,
    lastStudyTime: '2026-02-13'
  }
])

const studyRecords = ref([
  {
    courseTitle: 'Vue.js从入门到精通',
    lessonTitle: '组件基础',
    studyTime: '45分钟',
    lastStudyDate: '2026-02-14 15:30',
    status: '已完成'
  },
  {
    courseTitle: 'Spring Boot企业级开发',
    lessonTitle: 'Spring MVC基础',
    studyTime: '30分钟',
    lastStudyDate: '2026-02-13 10:15',
    status: '学习中'
  }
])

const notes = ref([
  {
    id: 1,
    title: 'Vue组件通信要点',
    content: '父子组件通信主要通过props和events实现...',
    courseTitle: 'Vue.js从入门到精通',
    createdTime: '2026-02-14 16:00'
  },
  {
    id: 2,
    title: 'Spring Boot配置详解',
    content: 'application.properties和application.yml的使用...',
    courseTitle: 'Spring Boot企业级开发',
    createdTime: '2026-02-13 11:30'
  }
])

onMounted(() => {
  loadUserInfo()
})

const loadUserInfo = () => {
  // 从store获取用户信息
  const storedInfo = userStore.userInfo
  if (storedInfo) {
    userInfo.value = { ...storedInfo }
    Object.assign(editForm, storedInfo)
  } else {
    // 模拟默认用户信息
    userInfo.value = {
      username: 'student1',
      nickname: '小明',
      email: 'student1@example.com',
      phone: '13800138000',
      avatar: '',
      gender: 1,
      signature: '热爱学习的前端开发者',
      role: 'STUDENT'
    }
    Object.assign(editForm, userInfo.value)
  }
}

const getRoleText = (role) => {
  const roleMap = {
    'STUDENT': '学生',
    'TEACHER': '教师',
    'ADMIN': '管理员'
  }
  return roleMap[role] || role
}

const handleSelect = (index) => {
  router.push(index)
}

const handleUserCommand = (command) => {
  if (command === 'profile') {
    activeMenu.value = 'profile'
  } else if (command === 'logout') {
    userStore.logout()
    router.push('/login')
  }
}

const handleMenuSelect = (index) => {
  activeMenu.value = index
}

const startEdit = () => {
  editing.value = true
}

const cancelEdit = () => {
  editing.value = false
  // 恢复原始数据
  Object.assign(editForm, userInfo.value)
}

const saveProfile = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        // 模拟保存
        Object.assign(userInfo.value, editForm)
        userStore.setUserInfo(userInfo.value)
        editing.value = false
        ElMessage.success('保存成功')
      } catch (error) {
        ElMessage.error('保存失败')
      }
    }
  })
}

const goToCourse = (id) => {
  router.push(`/course/${id}`)
}

const viewNote = (note) => {
  ElMessage.info(`查看笔记: ${note.title}`)
}
</script>

<style scoped>
.profile-page {
  min-height: 100vh;
  background-color: #f5f7fa;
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
}

.el-dropdown-link {
  cursor: pointer;
  color: #409eff;
  display: flex;
  align-items: center;
}

.main {
  max-width: 1200px;
  margin: 20px auto;
  padding: 0 20px;
}

.sidebar {
  position: sticky;
  top: 20px;
}

.user-card {
  margin-bottom: 20px;
  text-align: center;
}

.user-avatar {
  margin-bottom: 15px;
}

.user-info h3 {
  margin: 0 0 5px 0;
  color: #333;
}

.username {
  color: #999;
  margin: 0 0 5px 0;
}

.role {
  color: #409eff;
  font-weight: bold;
  margin: 0;
}

.side-menu {
  border: none;
}

.side-menu .el-menu-item {
  border-radius: 4px;
  margin-bottom: 5px;
}

.side-menu .el-menu-item.is-active {
  background-color: #ecf5ff;
  color: #409eff;
}

.content {
  min-height: 600px;
}

.panel {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.courses-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}

.course-card {
  cursor: pointer;
  transition: transform 0.3s;
}

.course-card:hover {
  transform: translateY(-5px);
}

.course-cover {
  width: 100%;
  height: 120px;
  object-fit: cover;
  border-radius: 4px;
}

.course-info h4 {
  margin: 10px 0 5px 0;
  color: #333;
}

.progress, .time {
  font-size: 14px;
  color: #666;
  margin: 5px 0;
}

.notes-list {
  max-height: 500px;
  overflow-y: auto;
}

.note-item {
  padding: 15px;
  border: 1px solid #eee;
  border-radius: 4px;
  margin-bottom: 15px;
  cursor: pointer;
  transition: border-color 0.3s;
}

.note-item:hover {
  border-color: #409eff;
}

.note-item h4 {
  margin: 0 0 10px 0;
  color: #333;
}

.content {
  color: #666;
  margin-bottom: 10px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.note-meta {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #999;
}
</style>