<template>
  <div class="dish-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>菜品管理</span>
          <el-button v-if="userStore.role === 1" type="primary" @click="handleAdd">新增菜品</el-button>
        </div>
      </template>

      <el-form :inline="true" :model="queryParams" style="margin-bottom: 20px;">
        <el-form-item label="菜品编号">
          <el-input v-model="queryParams.dishNo" placeholder="请输入菜品编号" clearable />
        </el-form-item>
        <el-form-item label="菜品名称">
          <el-input v-model="queryParams.dishName" placeholder="请输入菜品名称" clearable />
        </el-form-item>
        <el-form-item label="菜品类型">
          <el-select v-model="queryParams.typeId" placeholder="请选择类型" clearable>
            <el-option v-for="item in dishTypes" :key="item.id" :label="item.typeName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="fetchList">查询</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column label="索引" width="70">
          <template #default="{ $index }">
            {{ (queryParams.page - 1) * queryParams.size + $index + 1 }}
          </template>
        </el-table-column>
        <el-table-column prop="dishNo" label="菜品编号" width="120" sortable />
        <el-table-column prop="dishName" label="菜品名称" />
        <el-table-column label="菜品图片" width="120">
          <template #default="{ row }">
            <el-image v-if="row.dishImage" :src="row.dishImage" style="width: 60px; height: 60px;" fit="cover" :preview-src-list="[row.dishImage]">
              <template #error>
                <div class="image-error">
                  <el-icon size="20"><Picture /></el-icon>
                </div>
              </template>
            </el-image>
            <span v-else>暂无图片</span>
          </template>
        </el-table-column>
        <el-table-column prop="typeName" label="菜品类型" width="100" />
        <el-table-column prop="stock" label="库存" width="80" />
        <el-table-column label="价格" width="100">
          <template #default="{ row }">
            ¥{{ row.price }}
          </template>
        </el-table-column>
        <el-table-column prop="clickCount" label="点击次数" width="100" />
        <el-table-column label="是否上架" width="100">
          <template #default="{ row }">
            <el-tag v-if="userStore.role !== 1" :type="row.onShelf === 1 ? 'success' : 'info'">
              {{ row.onShelf === 1 ? '上架' : '下架' }}
            </el-tag>
            <el-switch v-else v-model="row.onShelf" :active-value="1" :inactive-value="0" @change="handleStatusChange(row)" />
          </template>
        </el-table-column>
        <el-table-column v-if="userStore.role === 1" label="操作" width="200">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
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

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="菜品编号" prop="dishNo">
          <el-input v-model="form.dishNo" placeholder="请输入菜品编号" />
        </el-form-item>
        <el-form-item label="菜品名称" prop="dishName">
          <el-input v-model="form.dishName" placeholder="请输入菜品名称" />
        </el-form-item>
        <el-form-item label="菜品图片">
          <ImageUpload v-model="form.dishImage" />
        </el-form-item>
        <el-form-item label="菜品类型" prop="typeId">
          <el-select v-model="form.typeId" placeholder="请选择类型">
            <el-option v-for="item in dishTypes" :key="item.id" :label="item.typeName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="库存" prop="stock">
          <el-input-number v-model="form.stock" :min="0" />
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input-number v-model="form.price" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="是否上架">
          <el-switch v-model="form.onShelf" :active-value="1" :inactive-value="0" />
        </el-form-item>
        <el-form-item label="菜品描述">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入菜品描述" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getDishList, addDish, updateDish, deleteDish, updateDishStatus, getDishTypeList } from '../../api/dish'
import { useUserStore } from '../../store/user'
import ImageUpload from '../../components/ImageUpload.vue'

const userStore = useUserStore()

const tableData = ref([])
const total = ref(0)
const dishTypes = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
const submitLoading = ref(false)
const editId = ref(null)

const queryParams = reactive({
  page: 1,
  size: 10,
  dishNo: '',
  dishName: '',
  typeId: null
})

const form = reactive({
  dishNo: '',
  dishName: '',
  dishImage: '',
  typeId: null,
  stock: 0,
  price: 0,
  onShelf: 1,
  description: ''
})

const rules = {
  dishNo: [{ required: true, message: '请输入菜品编号', trigger: 'blur' }],
  dishName: [{ required: true, message: '请输入菜品名称', trigger: 'blur' }],
  typeId: [{ required: true, message: '请选择菜品类型', trigger: 'change' }],
  stock: [{ required: true, message: '请输入库存', trigger: 'blur' }],
  price: [{ required: true, message: '请输入价格', trigger: 'blur' }]
}

const fetchDishTypes = async () => {
  try {
    const res = await getDishTypeList()
    dishTypes.value = res.data
  } catch (error) {
    console.error('获取菜品类型失败:', error)
  }
}

const fetchList = async () => {
  try {
    const res = await getDishList(queryParams)
    tableData.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error('获取列表失败:', error)
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增菜品'
  editId.value = null
  Object.assign(form, { dishNo: '', dishName: '', dishImage: '', typeId: null, stock: 0, price: 0, onShelf: 1, description: '' })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑菜品'
  editId.value = row.id
  Object.assign(form, {
    dishNo: row.dishNo,
    dishName: row.dishName,
    dishImage: row.dishImage,
    typeId: row.typeId,
    stock: row.stock,
    price: row.price,
    onShelf: row.onShelf,
    description: row.description
  })
  dialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定要删除该菜品吗？', '提示', {
    type: 'warning'
  }).then(async () => {
    try {
      await deleteDish(row.id)
      ElMessage.success('删除成功')
      fetchList()
    } catch (error) {
      console.error('删除失败:', error)
    }
  }).catch(() => {})
}

const handleStatusChange = async (row) => {
  try {
    await updateDishStatus(row.id, row.onShelf)
    ElMessage.success('状态更新成功')
  } catch (error) {
    console.error('状态更新失败:', error)
    row.onShelf = row.onShelf === 1 ? 0 : 1
  }
}

const handleSubmit = () => {
  formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        if (editId.value) {
          await updateDish(editId.value, form)
          ElMessage.success('更新成功')
        } else {
          await addDish(form)
          ElMessage.success('添加成功')
        }
        dialogVisible.value = false
        fetchList()
      } catch (error) {
        console.error('操作失败:', error)
      } finally {
        submitLoading.value = false
      }
    }
  })
}

onMounted(() => {
  fetchDishTypes()
  fetchList()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
