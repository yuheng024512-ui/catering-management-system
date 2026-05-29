<template>
  <div class="dish-order-container">
    <el-card>
      <template #header>
        <span>菜品订单管理</span>
      </template>

      <el-form :inline="true" :model="queryParams" style="margin-bottom: 20px;">
        <el-form-item label="订单状态">
          <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
            <el-option label="待付款" :value="1" />
            <el-option label="已付款" :value="2" />
            <el-option label="已完成" :value="3" />
            <el-option label="已取消" :value="4" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="fetchList">查询</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column type="index" label="索引" width="70" />
        <el-table-column prop="orderNo" label="订单编号" width="150" />
        <el-table-column prop="dishName" label="菜品名称" />
        <el-table-column prop="userName" label="下单用户" />
        <el-table-column prop="quantity" label="数量" width="80" />
        <el-table-column label="总价" width="100">
          <template #default="{ row }">
            ¥{{ row.totalPrice }}
          </template>
        </el-table-column>
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ getStatusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="下单时间" width="180">
          <template #default="{ row }">{{ formatDateTime(row.createTime) }}</template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button v-if="row.status === 1" type="success" link @click="handleStatus(row, 2)">确认付款</el-button>
            <el-button v-if="row.status === 2" type="primary" link @click="handleStatus(row, 3)">完成</el-button>
            <el-button v-if="row.status === 1" type="danger" link @click="handleStatus(row, 4)">取消</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="queryParams.page"
        v-model:page-size="queryParams.size"
        :page-sizes="[10, 20, 50]"
        :total="total"
        layout="total, sizes, prev, pager, next, jumper"
        style="margin-top: 20px; justify-content: flex-end;"
        @size-change="fetchList"
        @current-change="fetchList"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getDishOrderList, updateOrderStatus } from '../../api/dish'
import { formatDateTime } from '../../utils/format'

const tableData = ref([])
const total = ref(0)

const queryParams = reactive({
  page: 1,
  size: 10,
  status: null
})

const getStatusType = (status) => {
  const types = { 1: 'warning', 2: 'primary', 3: 'success', 4: 'info' }
  return types[status] || 'info'
}

const getStatusText = (status) => {
  const texts = { 1: '待付款', 2: '已付款', 3: '已完成', 4: '已取消' }
  return texts[status] || '未知'
}

const fetchList = async () => {
  try {
    const res = await getDishOrderList(queryParams)
    tableData.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error('获取列表失败:', error)
  }
}

const handleStatus = async (row, status) => {
  try {
    await updateOrderStatus(row.id, status)
    ElMessage.success('状态更新成功')
    fetchList()
  } catch (error) {
    console.error('状态更新失败:', error)
  }
}

onMounted(() => {
  fetchList()
})
</script>
