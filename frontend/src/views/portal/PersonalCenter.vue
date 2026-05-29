<template>
  <div class="personal-center">
    <div class="page-container">
      <div class="center-layout">
        <!-- 左侧菜单 -->
        <div class="side-menu">
          <div class="menu-header">
            <el-avatar :size="64" :src="userStore.avatar || undefined">
              {{ userStore.username?.charAt(0)?.toUpperCase() }}
            </el-avatar>
            <p class="menu-username">{{ userStore.realName || userStore.username }}</p>
          </div>
          <el-menu :default-active="activeMenu" router>
            <el-menu-item index="/portal/personal/profile">
              <el-icon><User /></el-icon>
              <span>个人中心</span>
            </el-menu-item>
            <el-menu-item index="/portal/personal/favorites">
              <el-icon><Star /></el-icon>
              <span>菜品收藏</span>
            </el-menu-item>
            <el-menu-item index="/portal/personal/orders">
              <el-icon><List /></el-icon>
              <span>菜品订单</span>
            </el-menu-item>
          </el-menu>
        </div>

        <!-- 右侧内容 -->
        <div class="content-area">
          <router-view />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { useUserStore } from '../../store/user'

const route = useRoute()
const userStore = useUserStore()

const activeMenu = computed(() => route.path)
</script>

<style scoped>
.personal-center { min-height: calc(100vh - 60px); background: #f5f7fa; }
.page-container { max-width: 1200px; margin: 0 auto; padding: 20px; }
.center-layout { display: flex; gap: 20px; }
.side-menu { width: 240px; background: #fff; border-radius: 8px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); flex-shrink: 0; }
.menu-header { padding: 24px; text-align: center; border-bottom: 1px solid #eee; }
.menu-username { margin: 12px 0 0; font-size: 16px; color: #333; }
.content-area { flex: 1; background: #fff; border-radius: 8px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); padding: 24px; min-height: 500px; }
</style>
