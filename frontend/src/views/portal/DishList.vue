<template>
  <div class="dish-list-page">
    <div class="page-container">
      <!-- 筛选栏 -->
      <div class="filter-bar">
        <el-select v-model="queryParams.typeId" placeholder="菜品类型" clearable style="width: 150px;">
          <el-option label="全部" :value="null" />
          <el-option v-for="item in dishTypes" :key="item.id" :label="item.typeName" :value="item.id" />
        </el-select>
        <el-input v-model="queryParams.dishNo" placeholder="菜品编号" clearable style="width: 150px;" />
        <el-input v-model="queryParams.dishName" placeholder="菜品名称" clearable style="width: 150px;" />
        <el-button type="primary" @click="handleSearch">搜索</el-button>
      </div>

      <!-- 菜品网格 -->
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="dish in dishes" :key="dish.id" style="margin-bottom: 20px;">
          <DishCard :dish="dish" />
        </el-col>
      </el-row>

      <div v-if="dishes.length === 0" class="empty-state">暂无菜品</div>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="queryParams.page"
          v-model:page-size="queryParams.size"
          :page-sizes="[8, 12, 24]"
          :total="total"
          layout="total, sizes, prev, pager, next"
          @size-change="fetchDishes"
          @current-change="fetchDishes"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { getDishList, getDishTypeList } from '../../api/dish'
import DishCard from '../../components/DishCard.vue'

const dishes = ref([])
const dishTypes = ref([])
const total = ref(0)

const queryParams = reactive({
  page: 1,
  size: 12,
  dishNo: '',
  dishName: '',
  typeId: null
})

const fetchDishes = async () => {
  try {
    const res = await getDishList(queryParams)
    dishes.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error('获取菜品失败:', error)
  }
}

const fetchDishTypes = async () => {
  try {
    const res = await getDishTypeList()
    dishTypes.value = res.data
  } catch (error) {
    console.error('获取菜品类型失败:', error)
  }
}

const handleSearch = () => {
  queryParams.page = 1
  fetchDishes()
}

onMounted(() => {
  fetchDishTypes()
  fetchDishes()
})
</script>

<style scoped>
.dish-list-page {
  min-height: calc(100vh - 60px);
  background: #f5f7fa;
}

.page-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.filter-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 24px;
  flex-wrap: wrap;
}

.pagination-container {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}

.empty-state {
  text-align: center;
  color: #999;
  padding: 60px;
  font-size: 14px;
}
</style>
