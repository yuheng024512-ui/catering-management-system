<template>
  <div class="dish-comment-container">
    <el-card>
      <template #header>
        <span>菜品评价管理</span>
      </template>

      <el-form :inline="true" :model="queryParams" style="margin-bottom: 20px;">
        <el-form-item label="菜品ID">
          <el-input v-model="queryParams.dishId" placeholder="请输入菜品ID" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="fetchList">查询</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column type="index" label="索引" width="80" />
        <el-table-column prop="dishName" label="菜品名称" />
        <el-table-column prop="userName" label="评价用户" />
        <el-table-column prop="content" label="评价内容" show-overflow-tooltip />
        <el-table-column label="评分" width="100">
          <template #default="{ row }">
            <el-rate v-model="row.rating" disabled />
          </template>
        </el-table-column>
        <el-table-column label="评价时间" width="180">
          <template #default="{ row }">{{ formatDateTime(row.createTime) }}</template>
        </el-table-column>
        <el-table-column label="操作" width="100">
          <template #default="{ row }">
            <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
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
import { ElMessage, ElMessageBox } from 'element-plus'
import { getDishCommentList, deleteDishComment } from '../../api/dish'
import { formatDateTime } from '../../utils/format'

const tableData = ref([])
const total = ref(0)

const queryParams = reactive({
  page: 1,
  size: 10,
  dishId: null
})

const fetchList = async () => {
  try {
    const res = await getDishCommentList(queryParams)
    tableData.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error('获取列表失败:', error)
  }
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该评价吗？', '提示', {
    type: 'warning'
  }).then(async () => {
    try {
      await deleteDishComment(row.id)
      ElMessage.success('删除成功')
      fetchList()
    } catch (error) {
      console.error('删除失败:', error)
    }
  }).catch(() => {})
}

onMounted(() => {
  fetchList()
})
</script>
