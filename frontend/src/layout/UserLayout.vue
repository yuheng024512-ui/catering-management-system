<template>
  <div class="user-layout">
    <TopNav />
    <div class="main-content">
      <router-view />
    </div>
  </div>
</template>

<script setup>
import TopNav from '../components/TopNav.vue'
</script>

<style scoped>
.user-layout {
  min-height: 100vh;
  background: #f5f7fa;
}

.main-content {
  padding-top: 60px;
  min-height: calc(100vh - 60px);
}
</style>
