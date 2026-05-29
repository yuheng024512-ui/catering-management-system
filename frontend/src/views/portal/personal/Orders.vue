<template>
  <div class="orders-page">
    <h2 class="page-title">菜品订单</h2>
    <el-table :data="orders" border style="width: 100%;" v-if="orders.length > 0">
      <el-table-column type="index" label="序号" width="70" />
      <el-table-column prop="orderNo" label="订单编号" width="180" />
      <el-table-column prop="dishName" label="菜品名称" />
      <el-table-column prop="quantity" label="数量" width="80" />
      <el-table-column label="总价" width="120">
        <template #default="{ row }">¥{{ row.totalPrice?.toFixed(2) }}</template>
      </el-table-column>
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="statusType(row.status)">{{ statusText(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="下单时间" width="180">
        <template #default="{ row }">{{ formatDateTime(row.createTime) }}</template>
      </el-table-column>
    </el-table>
    <div v-else class="empty-state">
      <p>暂无订单</p>
      <el-button type="primary" @click="router.push('/portal/dishes')">去下单</el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getDishOrderList } from '../../../api/dish'
import { useUserStore } from '../../../store/user'
import { formatDateTime } from '../../../utils/format'

const router = useRouter()
const userStore = useUserStore()
const orders = ref([])

const statusText = (status) => {
  const map = { 1: '待付款', 2: '已付款', 3: '已完成', 4: '已取消' }
  return map[status] || '未知'
}

const statusType = (status) => {
  const map = { 1: 'warning', 2: 'primary', 3: 'success', 4: 'info' }
  return map[status] || 'info'
}

onMounted(async () => {
  try {
    const res = await getDishOrderList({ page: 1, size: 100, userId: userStore.userId })
    orders.value = res.data.records
  } catch (error) {
    console.error('获取订单失败:', error)
  }
})
</script>

<style scoped>
.page-title { font-size: 20px; color: #333; margin: 0 0 24px 0; }
.empty-state { text-align: center; padding: 60px; color: #999; }
.empty-state p { margin-bottom: 16px; }
</style>
