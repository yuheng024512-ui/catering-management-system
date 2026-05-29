<template>
  <div class="dish-detail-page">
    <!-- 顶部蓝色横栏 -->
    <div class="top-bar">
      <div class="bar-container">
        <el-button text class="home-btn" @click="router.push('/portal/home')">
          <el-icon><HomeFilled /></el-icon> 首页
        </el-button>
        <el-button text class="fav-btn" @click="handleFavorite">
          <el-icon :class="{ 'is-favorited': isFavorited }"><Star /></el-icon>
          {{ isFavorited ? '已收藏' : '收藏' }}
        </el-button>
      </div>
    </div>

    <div class="detail-container">
      <!-- 左侧：菜品详情 -->
      <div class="detail-left">
        <div class="dish-image">
          <el-image v-if="dish.dishImage" :src="dish.dishImage" fit="cover" style="width:100%;height:100%;">
            <template #error>
              <div class="placeholder-image"><el-icon size="80"><Picture /></el-icon></div>
            </template>
          </el-image>
          <div v-else class="placeholder-image"><el-icon size="80"><Picture /></el-icon></div>
        </div>
        <div class="dish-info">
          <h1 class="dish-name">{{ dish.dishName }}</h1>
          <div class="info-row">
            <span class="label">菜品编号：</span>
            <span>{{ dish.dishNo }}</span>
          </div>
          <div class="info-row">
            <span class="label">菜品类型：</span>
            <span>{{ dish.typeName }}</span>
          </div>
          <div class="info-row">
            <span class="label">库存：</span>
            <span>{{ dish.stock }}</span>
          </div>
          <div class="info-row price-row">
            <span class="label">价格：</span>
            <span class="price">¥{{ dish.price?.toFixed(2) }}</span>
          </div>
          <div class="info-row">
            <span class="label">点击次数：</span>
            <span>{{ dish.clickCount }}</span>
          </div>
          <div class="action-row">
            <el-input-number v-model="quantity" :min="1" :max="dish.stock || 99" />
            <el-button type="primary" size="large" @click="handleOrder">立即预定</el-button>
            <el-button type="warning" size="large" @click="showComment = true">评价</el-button>
          </div>
        </div>

        <!-- 评价列表 -->
        <div class="comment-section">
          <h3 class="comment-title">用户评价</h3>
          <div v-for="c in comments" :key="c.id" class="comment-item">
            <div class="comment-header">
              <span class="comment-user">{{ c.userName || '匿名用户' }}</span>
              <el-rate v-model="c.rating" disabled size="small" />
            </div>
            <p class="comment-content">{{ c.content }}</p>
            <span class="comment-time">{{ formatDateTime(c.createTime) }}</span>
          </div>
          <div v-if="comments.length === 0" class="no-comment">暂无评价</div>
        </div>
      </div>

      <!-- 右侧：系统推荐 -->
      <div class="detail-right">
        <div class="recommend-header">
          <h3>系统推荐</h3>
        </div>
        <div class="recommend-list">
          <div v-for="item in recommendations" :key="item.id" class="recommend-item" @click="router.push(`/portal/dishes/${item.id}`)">
            <div class="recommend-image">
              <img v-if="item.dishImage" :src="item.dishImage" :alt="item.dishName" />
              <div v-else class="small-placeholder">
                <el-icon size="24"><Picture /></el-icon>
              </div>
            </div>
            <div class="recommend-info">
              <p class="recommend-name">{{ item.dishName }}</p>
              <p class="recommend-price">¥{{ item.price?.toFixed(2) }}</p>
            </div>
          </div>
          <div v-if="recommendations.length === 0" class="empty-recommend">暂无推荐</div>
        </div>
      </div>
    </div>

    <!-- 评价弹窗 -->
    <el-dialog v-model="showComment" title="发表评价" width="500px">
      <el-form label-width="60px">
        <el-form-item label="评分">
          <el-rate v-model="commentForm.rating" show-text :texts="['很差','差','一般','好','很好']" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="commentForm.content" type="textarea" :rows="4" placeholder="请输入评价内容" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showComment = false">取消</el-button>
        <el-button type="primary" @click="submitComment">提交评价</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getDishById, getDishCommentList } from '../../api/dish'
import { addFavorite, createOrder, getRecommendations } from '../../api/userPortal'
import { getDishFavoriteList } from '../../api/dish'
import request from '../../utils/request'
import { useUserStore } from '../../store/user'
import { formatDateTime } from '../../utils/format'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const dish = ref({})
const recommendations = ref([])
const comments = ref([])
const quantity = ref(1)
const isFavorited = ref(false)
const showComment = ref(false)
const commentForm = reactive({ rating: 5, content: '' })

const fetchDish = async () => {
  try {
    const res = await getDishById(route.params.id)
    dish.value = res.data
    fetchRecommendations()
    checkFavorite()
    fetchComments()
  } catch (error) {
    console.error('获取菜品详情失败:', error)
  }
}

const fetchComments = async () => {
  try {
    const res = await getDishCommentList({ page: 1, size: 50, dishId: Number(route.params.id) })
    comments.value = res.data.records || []
  } catch (error) {
    console.error('获取评价失败:', error)
  }
}

const submitComment = async () => {
  if (!userStore.token) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  if (!commentForm.content.trim()) {
    ElMessage.warning('请输入评价内容')
    return
  }
  try {
    await request.post('/dish-comments', {
      dishId: Number(route.params.id),
      rating: commentForm.rating,
      content: commentForm.content
    })
    ElMessage.success('评价成功')
    showComment.value = false
    commentForm.rating = 5
    commentForm.content = ''
    fetchComments()
  } catch (error) {
    console.error('评价失败:', error)
  }
}

const fetchRecommendations = async () => {
  try {
    const res = await getRecommendations(route.params.id)
    recommendations.value = res.data || []
  } catch (error) {
    console.error('获取推荐失败:', error)
  }
}

const checkFavorite = async () => {
  if (!userStore.token) return
  try {
    const res = await getDishFavoriteList({ page: 1, size: 100, userId: userStore.userId })
    isFavorited.value = res.data.records.some(f => f.dishId === Number(route.params.id))
  } catch (error) {
    console.error('检查收藏状态失败:', error)
  }
}

const handleFavorite = async () => {
  if (!userStore.token) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  if (isFavorited.value) {
    ElMessage.info('已经收藏过了')
    return
  }
  try {
    await addFavorite(Number(route.params.id))
    isFavorited.value = true
    ElMessage.success('收藏成功')
  } catch (error) {
    console.error('收藏失败:', error)
  }
}

const handleOrder = async () => {
  if (!userStore.token) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  try {
    await ElMessageBox.confirm(`确定预定 ${dish.value.dishName} x${quantity.value}？`, '确认预定', {
      type: 'info'
    })
    await createOrder({ dishId: Number(route.params.id), quantity: quantity.value })
    ElMessage.success('预定成功！')
    fetchDish()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('预定失败:', error)
    }
  }
}

watch(() => route.params.id, () => {
  if (route.params.id) {
    fetchDish()
  }
})

onMounted(() => {
  fetchDish()
})
</script>

<style scoped>
.dish-detail-page {
  min-height: calc(100vh - 60px);
  background: #f5f7fa;
}

.top-bar {
  background: #409EFF;
  padding: 10px 0;
}

.bar-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
}

.home-btn, .fav-btn {
  color: #fff !important;
  font-size: 14px;
}

.is-favorited {
  color: #ff4757 !important;
}

.detail-container {
  max-width: 1200px;
  margin: 20px auto;
  padding: 0 20px;
  display: flex;
  gap: 24px;
}

.detail-left {
  flex: 1;
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.dish-image {
  width: 100%;
  height: 360px;
  overflow: hidden;
}

.dish-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.placeholder-image {
  width: 100%;
  height: 100%;
  background: #f0f0f0;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #ccc;
}

.dish-info {
  padding: 24px;
}

.dish-name {
  font-size: 28px;
  color: #333;
  margin: 0 0 20px 0;
}

.info-row {
  display: flex;
  margin-bottom: 12px;
  font-size: 14px;
  color: #666;
}

.label {
  color: #999;
  width: 80px;
}

.price-row .price {
  font-size: 24px;
  font-weight: bold;
  color: #ff4757;
}

.action-row {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-top: 24px;
}

.detail-right {
  width: 300px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  align-self: flex-start;
}

.recommend-header {
  padding: 16px;
  border-bottom: 1px solid #eee;
}

.recommend-header h3 {
  margin: 0;
  font-size: 16px;
  color: #333;
}

.recommend-list {
  padding: 12px;
}

.recommend-item {
  display: flex;
  gap: 12px;
  padding: 10px;
  border-radius: 4px;
  cursor: pointer;
  transition: background 0.2s;
}

.recommend-item:hover {
  background: #f5f7fa;
}

.recommend-image {
  width: 60px;
  height: 60px;
  border-radius: 4px;
  overflow: hidden;
  flex-shrink: 0;
}

.recommend-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.small-placeholder {
  width: 100%;
  height: 100%;
  background: #f0f0f0;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #ccc;
}

.recommend-info {
  flex: 1;
}

.recommend-name {
  font-size: 13px;
  color: #333;
  margin: 0 0 4px 0;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.recommend-price {
  font-size: 14px;
  font-weight: bold;
  color: #ff4757;
  margin: 0;
}

.empty-recommend {
  text-align: center;
  color: #999;
  padding: 20px;
  font-size: 13px;
}

.comment-section {
  margin-top: 24px;
  padding: 0 24px 24px;
  border-top: 1px solid #eee;
}

.comment-title {
  font-size: 18px;
  color: #333;
  margin: 0 0 16px 0;
}

.comment-item {
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.comment-header {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 8px;
}

.comment-user {
  font-weight: bold;
  color: #333;
  font-size: 14px;
}

.comment-content {
  font-size: 14px;
  color: #666;
  margin: 0 0 4px 0;
  line-height: 1.6;
}

.comment-time {
  font-size: 12px;
  color: #999;
}

.no-comment {
  text-align: center;
  color: #999;
  padding: 20px;
}
</style>
