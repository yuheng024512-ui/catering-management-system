<template>
  <div class="top-nav">
    <div class="nav-container">
      <div class="logo" @click="router.push('/portal/home')">
        <span class="logo-text">多滋味餐饮</span>
      </div>
      <div class="nav-links">
        <router-link to="/portal/home" class="nav-item" active-class="active">
          <el-icon><HomeFilled /></el-icon>
          <span>首页</span>
        </router-link>
        <router-link to="/portal/dishes" class="nav-item" active-class="active">
          <el-icon><Dish /></el-icon>
          <span>菜品</span>
        </router-link>
        <router-link to="/portal/forum" class="nav-item" active-class="active">
          <el-icon><ChatDotSquare /></el-icon>
          <span>论坛</span>
        </router-link>
        <router-link to="/portal/announcements" class="nav-item" active-class="active">
          <el-icon><Bell /></el-icon>
          <span>公告信息</span>
        </router-link>
        <router-link to="/portal/hotel-intro" class="nav-item" active-class="active">
          <el-icon><OfficeBuilding /></el-icon>
          <span>酒店介绍</span>
        </router-link>
        <router-link to="/portal/contact" class="nav-item" active-class="active">
          <el-icon><Phone /></el-icon>
          <span>联系我们</span>
        </router-link>
        <router-link to="/portal/personal" class="nav-item" active-class="active">
          <el-icon><User /></el-icon>
          <span>个人中心</span>
        </router-link>
        <router-link v-if="userStore.role === 1 || userStore.role === 2" to="/dashboard" class="nav-item" active-class="active">
          <el-icon><Setting /></el-icon>
          <span>后台管理</span>
        </router-link>
      </div>
      <div class="nav-right">
        <template v-if="userStore.token">
          <el-dropdown @command="handleCommand">
            <span class="user-info">
              <el-avatar :size="32" :src="userStore.avatar || undefined">
                {{ userStore.username?.charAt(0)?.toUpperCase() }}
              </el-avatar>
              <span class="username">{{ userStore.realName || userStore.username }}</span>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="personal">个人中心</el-dropdown-item>
                <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <template v-else>
          <el-button type="primary" @click="router.push('/login')">登录</el-button>
        </template>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '../store/user'

const router = useRouter()
const userStore = useUserStore()

const handleCommand = (command) => {
  if (command === 'personal') {
    router.push('/portal/personal')
  } else if (command === 'logout') {
    userStore.logout()
    router.push('/portal/home')
  }
}
</script>

<style scoped>
.top-nav {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: 60px;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  z-index: 1000;
}

.nav-container {
  max-width: 1200px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  align-items: center;
  padding: 0 20px;
}

.logo {
  cursor: pointer;
  margin-right: 40px;
}

.logo-text {
  font-size: 20px;
  font-weight: bold;
  color: #409EFF;
}

.nav-links {
  display: flex;
  flex: 1;
  gap: 8px;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 4px;
  padding: 8px 16px;
  border-radius: 4px;
  text-decoration: none;
  color: #333;
  font-size: 14px;
  transition: all 0.3s;
}

.nav-item:hover {
  background: #ecf5ff;
  color: #409EFF;
}

.nav-item.active {
  background: #409EFF;
  color: #fff;
}

.nav-right {
  margin-left: 20px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
}

.username {
  font-size: 14px;
  color: #333;
}
</style>
