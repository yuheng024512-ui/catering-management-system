<template>
  <div class="announcement-page">
    <div class="page-container">
      <div class="section-header">
        <h2>公告信息</h2>
        <div class="section-line"></div>
      </div>
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="8" v-for="item in announcements" :key="item.id">
          <div class="announcement-card">
            <div class="card-header">
              <h3>{{ item.title }}</h3>
            </div>
            <div class="card-body">
              <p class="card-content">{{ item.content }}</p>
              <p class="card-time">发布时间：{{ formatDateTime(item.createTime) }}</p>
            </div>
          </div>
        </el-col>
      </el-row>
      <div v-if="announcements.length === 0" class="empty-state">暂无公告</div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAnnouncementList } from '../../api/announcement'
import { formatDateTime } from '../../utils/format'

const announcements = ref([])

onMounted(async () => {
  try {
    const res = await getAnnouncementList({ page: 1, size: 50 })
    announcements.value = res.data.records
  } catch (error) {
    console.error('获取公告失败:', error)
  }
})
</script>

<style scoped>
.announcement-page { min-height: calc(100vh - 60px); background: #f5f7fa; }
.page-container { max-width: 1200px; margin: 0 auto; padding: 20px; }
.section-header { text-align: center; margin-bottom: 30px; }
.section-header h2 { font-size: 24px; color: #333; margin-bottom: 10px; }
.section-line { width: 60px; height: 3px; background: #409EFF; margin: 0 auto; }
.announcement-card { background: #fff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 12px rgba(0,0,0,0.1); margin-bottom: 20px; }
.card-header { padding: 16px; background: #409EFF; color: #fff; }
.card-header h3 { margin: 0; font-size: 16px; }
.card-body { padding: 16px; }
.card-content { font-size: 14px; color: #666; margin: 0 0 12px 0; line-height: 1.6; }
.card-time { font-size: 12px; color: #999; margin: 0; }
.empty-state { text-align: center; color: #999; padding: 40px; }
</style>
