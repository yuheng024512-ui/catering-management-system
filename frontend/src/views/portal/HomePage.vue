<template>
  <div class="home-page">
    <!-- 轮播图区域 -->
    <section class="carousel-section">
      <el-carousel height="360px" :interval="4000" arrow="hover">
        <el-carousel-item v-for="item in carousels" :key="item.id">
          <div class="carousel-item" :style="{ background: `url(${item.imageUrl}) center/cover no-repeat` }">
            <div class="carousel-overlay">
              <h2>{{ item.title }}</h2>
            </div>
          </div>
        </el-carousel-item>
        <el-carousel-item v-if="carousels.length === 0">
          <div class="carousel-item carousel-placeholder">
            <el-icon size="80"><Picture /></el-icon>
            <p>暂无轮播图</p>
          </div>
        </el-carousel-item>
      </el-carousel>
    </section>

    <!-- 公告信息展示区 -->
    <section class="section announcement-section">
      <div class="section-header">
        <h2>NEWS公告信息展示</h2>
        <div class="section-line"></div>
      </div>
      <div class="announcement-list">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="item in announcements" :key="item.id">
            <div class="announcement-card" @click="router.push('/portal/announcements')">
              <div class="card-image">
                <el-icon size="48"><Bell /></el-icon>
              </div>
              <div class="card-content">
                <h3 class="card-title">{{ item.title }}</h3>
                <p class="card-time">{{ formatDateTime(item.createTime) }}</p>
              </div>
            </div>
          </el-col>
        </el-row>
        <div v-if="announcements.length === 0" class="empty-state">暂无公告信息</div>
      </div>
    </section>

    <!-- 菜品展示区 -->
    <section class="section dish-section">
      <div class="section-header">
        <h2>DATA SHOW 菜品展示</h2>
        <div class="section-line"></div>
      </div>
      <div class="dish-grid">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="dish in dishes" :key="dish.id">
            <DishCard :dish="dish" />
          </el-col>
        </el-row>
        <div v-if="dishes.length === 0" class="empty-state">暂无菜品</div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getAnnouncementList } from '../../api/announcement'
import { getDishList } from '../../api/dish'
import { getCarouselList } from '../../api/carousel'
import { formatDateTime } from '../../utils/format'
import DishCard from '../../components/DishCard.vue'

const router = useRouter()
const carousels = ref([])
const announcements = ref([])
const dishes = ref([])

onMounted(async () => {
  try {
    const [carouselRes, announcementRes, dishRes] = await Promise.all([
      getCarouselList({ page: 1, size: 5 }),
      getAnnouncementList({ page: 1, size: 4 }),
      getDishList({ page: 1, size: 8 })
    ])
    carousels.value = carouselRes.data.records || []
    announcements.value = announcementRes.data.records || []
    dishes.value = dishRes.data.records || []
  } catch (error) {
    console.error('获取数据失败:', error)
  }
})
</script>

<style scoped>
.home-page {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.carousel-section {
  margin-bottom: 30px;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.carousel-item {
  width: 100%;
  height: 360px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.carousel-placeholder {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  flex-direction: column;
}

.carousel-overlay {
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.3);
  display: flex;
  align-items: center;
  justify-content: center;
}

.carousel-overlay h2 {
  color: #fff;
  font-size: 32px;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.5);
}

.section {
  margin-bottom: 40px;
}

.section-header {
  text-align: center;
  margin-bottom: 30px;
}

.section-header h2 {
  font-size: 24px;
  color: #333;
  margin-bottom: 10px;
}

.section-line {
  width: 60px;
  height: 3px;
  background: #409EFF;
  margin: 0 auto;
}

.announcement-card {
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  margin-bottom: 20px;
  cursor: pointer;
  transition: all 0.3s;
}

.announcement-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
}

.card-image {
  height: 120px;
  background: linear-gradient(135deg, #409EFF, #66b1ff);
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
}

.card-content {
  padding: 12px;
}

.card-title {
  font-size: 14px;
  color: #333;
  margin: 0 0 8px 0;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.card-time {
  font-size: 12px;
  color: #999;
  margin: 0;
}

.dish-grid {
  margin-bottom: 20px;
}

.empty-state {
  text-align: center;
  color: #999;
  padding: 40px;
  font-size: 14px;
}
</style>
