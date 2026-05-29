<template>
  <div class="hotel-intro-page">
    <div class="page-container">
      <div class="section-header">
        <h2>{{ pageData.title || '酒店介绍' }}</h2>
        <div class="section-line"></div>
      </div>
      <div class="content-card">
        <div class="content-text">{{ pageData.content || '暂无介绍信息' }}</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getSinglePageByKey } from '../../api/singlePage'

const pageData = ref({})

onMounted(async () => {
  try {
    const res = await getSinglePageByKey('about')
    pageData.value = res.data || {}
  } catch (error) {
    console.error('获取酒店介绍失败:', error)
  }
})
</script>

<style scoped>
.hotel-intro-page { min-height: calc(100vh - 60px); background: #f5f7fa; }
.page-container { max-width: 800px; margin: 0 auto; padding: 40px 20px; }
.section-header { text-align: center; margin-bottom: 30px; }
.section-header h2 { font-size: 24px; color: #333; margin-bottom: 10px; }
.section-line { width: 60px; height: 3px; background: #409EFF; margin: 0 auto; }
.content-card { background: #fff; border-radius: 8px; padding: 40px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); }
.content-text { font-size: 16px; color: #666; line-height: 2; white-space: pre-wrap; }
</style>
