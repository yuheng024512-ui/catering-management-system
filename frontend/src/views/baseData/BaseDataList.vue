<template>
  <div class="statistics-page">
    <el-row :gutter="20">
      <!-- 上左：最受欢迎菜品TOP10 -->
      <el-col :span="12">
        <el-card>
          <template #header><span>最受欢迎菜品 TOP10</span></template>
          <div ref="topDishesChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <!-- 上右：菜品类型分布 -->
      <el-col :span="12">
        <el-card>
          <template #header><span>菜品类型分布</span></template>
          <div ref="typeChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>
    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 下左：每日收入统计 -->
      <el-col :span="12">
        <el-card>
          <template #header><span>每日收入统计</span></template>
          <div ref="revenueChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <!-- 下右：最新评价 -->
      <el-col :span="12">
        <el-card>
          <template #header><span>最新评价</span></template>
          <div class="review-list">
            <div v-for="item in latestComments" :key="item.id" class="review-item">
              <div class="review-header">
                <span class="review-user">{{ item.userName || '匿名用户' }}</span>
                <el-rate v-model="item.rating" disabled size="small" />
              </div>
              <div class="review-dish">菜品：{{ item.dishName }}</div>
              <div class="review-content">{{ item.content }}</div>
              <div class="review-time">{{ formatDateTime(item.createTime) }}</div>
            </div>
            <div v-if="latestComments.length === 0" class="empty-state">暂无评价</div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getDishList, getDishOrderList, getDishCommentList } from '../../api/dish'
import { formatDateTime } from '../../utils/format'

const topDishesChart = ref(null)
const typeChart = ref(null)
const revenueChart = ref(null)
const latestComments = ref([])

onMounted(async () => {
  try {
    const [dishRes, orderRes, commentRes] = await Promise.all([
      getDishList({ page: 1, size: 100 }),
      getDishOrderList({ page: 1, size: 500 }),
      getDishCommentList({ page: 1, size: 5 })
    ])

    const dishes = dishRes.data.records || []
    const orders = orderRes.data.records || []
    latestComments.value = commentRes.data.records || []

    await nextTick()

    // TOP10菜品柱状图
    if (topDishesChart.value) {
      const chart1 = echarts.init(topDishesChart.value)
      const top10 = [...dishes].sort((a, b) => (b.clickCount || 0) - (a.clickCount || 0)).slice(0, 10)
      chart1.setOption({
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: top10.map(d => d.dishName || ''), axisLabel: { rotate: 30, fontSize: 11 } },
        yAxis: { type: 'value', name: '点击量' },
        series: [{ type: 'bar', data: top10.map(d => d.clickCount || 0), itemStyle: { color: '#409EFF' } }]
      })
    }

    // 菜品类型饼图
    if (typeChart.value) {
      const chart2 = echarts.init(typeChart.value)
      const typeCount = {}
      dishes.forEach(d => { const n = d.typeName || '未分类'; typeCount[n] = (typeCount[n] || 0) + 1 })
      chart2.setOption({
        tooltip: { trigger: 'item', formatter: '{b}: {c}种 ({d}%)' },
        legend: { bottom: 0 },
        series: [{ type: 'pie', radius: ['40%', '70%'], data: Object.entries(typeCount).map(([name, value]) => ({ name, value })) }]
      })
    }

    // 每日收入柱状折线图（只统计已付款和已完成的订单）
    if (revenueChart.value) {
      const chart3 = echarts.init(revenueChart.value)
      const daily = {}
      orders.filter(o => o.status >= 2).forEach(o => {
        const date = o.createTime?.substring(0, 10)
        if (date) daily[date] = (daily[date] || 0) + Number(o.totalPrice || 0)
      })
      const dates = Object.keys(daily).sort().slice(-7)
      const vals = dates.map(d => Number((daily[d] || 0).toFixed(2)))
      chart3.setOption({
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: dates },
        yAxis: { type: 'value', name: '¥' },
        series: [
          { type: 'bar', data: vals, name: '收入', itemStyle: { color: '#67C23A' } },
          { type: 'line', data: vals, name: '趋势', smooth: true, itemStyle: { color: '#E6A23C' } }
        ]
      })
    }
  } catch (e) {
    console.error('统计数据加载失败:', e)
  }
})
</script>

<style scoped>
.statistics-page { padding: 0; }
.review-list { max-height: 300px; overflow-y: auto; }
.review-item { padding: 12px; border-bottom: 1px solid #f0f0f0; }
.review-item:last-child { border-bottom: none; }
.review-header { display: flex; align-items: center; gap: 8px; margin-bottom: 4px; }
.review-user { font-weight: bold; color: #333; }
.review-dish { font-size: 13px; color: #666; margin-bottom: 4px; }
.review-content { font-size: 14px; color: #333; margin-bottom: 4px; }
.review-time { font-size: 12px; color: #999; }
.empty-state { text-align: center; color: #999; padding: 40px; }
</style>
