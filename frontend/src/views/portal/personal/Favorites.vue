<template>
  <div class="favorites-page">
    <h2 class="page-title">菜品收藏</h2>
    <el-row :gutter="20" v-if="favorites.length > 0">
      <el-col :xs="24" :sm="12" :md="8" v-for="fav in favorites" :key="fav.id" style="margin-bottom: 20px;">
        <div class="fav-card">
          <DishCard :dish="{ id: fav.dishId, dishName: fav.dishName, price: fav.price, dishImage: fav.dishImage }" />
          <el-button class="unfav-btn" type="danger" size="small" @click="handleUnfavorite(fav)">取消收藏</el-button>
        </div>
      </el-col>
    </el-row>
    <div v-else class="empty-state">
      <p>暂无收藏</p>
      <el-button type="primary" @click="router.push('/portal/dishes')">去逛逛</el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getDishFavoriteList, deleteDishFavorite } from '../../../api/dish'
import { useUserStore } from '../../../store/user'
import DishCard from '../../../components/DishCard.vue'

const router = useRouter()
const userStore = useUserStore()
const favorites = ref([])

const fetchFavorites = async () => {
  try {
    const res = await getDishFavoriteList({ page: 1, size: 100, userId: userStore.userId })
    favorites.value = res.data.records
  } catch (error) {
    console.error('获取收藏失败:', error)
  }
}

const handleUnfavorite = async (fav) => {
  try {
    await ElMessageBox.confirm('确定取消收藏？', '提示', { type: 'warning' })
    await deleteDishFavorite(fav.id)
    ElMessage.success('已取消收藏')
    fetchFavorites()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('取消收藏失败:', error)
    }
  }
}

onMounted(() => fetchFavorites())
</script>

<style scoped>
.page-title { font-size: 20px; color: #333; margin: 0 0 24px 0; }
.fav-card { position: relative; }
.unfav-btn { position: absolute; top: 8px; right: 8px; z-index: 10; }
.empty-state { text-align: center; padding: 60px; color: #999; }
.empty-state p { margin-bottom: 16px; }
</style>
