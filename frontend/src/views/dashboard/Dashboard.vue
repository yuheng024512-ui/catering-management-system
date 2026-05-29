<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <template #header>
            <div class="card-header">
              <span>菜品总数</span>
              <el-icon><Dish /></el-icon>
            </div>
          </template>
          <div class="stat-value">{{ stats.dishCount }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <template #header>
            <div class="card-header">
              <span>订单总数</span>
              <el-icon><List /></el-icon>
            </div>
          </template>
          <div class="stat-value">{{ stats.orderCount }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <template #header>
            <div class="card-header">
              <span>用户总数</span>
              <el-icon><User /></el-icon>
            </div>
          </template>
          <div class="stat-value">{{ stats.userCount }}</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card" shadow="hover">
          <template #header>
            <div class="card-header">
              <span>供应商数量</span>
              <el-icon><Van /></el-icon>
            </div>
          </template>
          <div class="stat-value">{{ stats.supplierCount }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>最新公告</span>
          </template>
          <el-table :data="announcements" style="width: 100%">
            <el-table-column prop="title" label="标题" />
            <el-table-column label="发布时间" width="180">
              <template #default="{ row }">{{ formatDateTime(row.createTime) }}</template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>热门菜品</span>
          </template>
          <el-table :data="hotDishes" style="width: 100%">
            <el-table-column prop="dishName" label="菜品名称" />
            <el-table-column prop="price" label="价格" width="100">
              <template #default="{ row }">
                ¥{{ row.price }}
              </template>
            </el-table-column>
            <el-table-column prop="clickCount" label="点击量" width="100" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getDishList } from '../../api/dish'
import { getAnnouncementList } from '../../api/announcement'
import { getUserList } from '../../api/user'
import { getSupplierList } from '../../api/supplier'
import { getDishOrderList } from '../../api/dish'
import { formatDateTime } from '../../utils/format'

const stats = ref({
  dishCount: 0,
  orderCount: 0,
  userCount: 0,
  supplierCount: 0
})

const announcements = ref([])
const hotDishes = ref([])

onMounted(async () => {
  try {
    const [dishRes, orderRes, userRes, supplierRes, announcementRes] = await Promise.all([
      getDishList({ page: 1, size: 10 }),
      getDishOrderList({ page: 1, size: 1 }),
      getUserList({ page: 1, size: 1, role: 3 }),
      getSupplierList({ page: 1, size: 1 }),
      getAnnouncementList({ page: 1, size: 5 })
    ])

    stats.value.dishCount = dishRes.data.total
    stats.value.orderCount = orderRes.data.total
    stats.value.userCount = userRes.data.total
    stats.value.supplierCount = supplierRes.data.total
    announcements.value = announcementRes.data.records

    const sortedDishes = [...dishRes.data.records].sort((a, b) => b.clickCount - a.clickCount)
    hotDishes.value = sortedDishes.slice(0, 5)
  } catch (error) {
    console.error('获取统计数据失败:', error)
  }
})
</script>

<style scoped>
.stat-card {
  padding: 0;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.stat-value {
  font-size: 36px;
  font-weight: bold;
  color: #409EFF;
  text-align: center;
  margin-top: 10px;
}
</style>
