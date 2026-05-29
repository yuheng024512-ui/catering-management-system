<template>
  <div class="profile-page">
    <h2 class="page-title">个人信息</h2>

    <!-- 头像区 -->
    <div class="avatar-section">
      <el-avatar :size="80" :src="form.avatar || undefined">
        {{ form.username?.charAt(0)?.toUpperCase() }}
      </el-avatar>
    </div>

    <!-- 表单 -->
    <el-form :model="form" label-width="100px" style="max-width: 500px;">
      <el-form-item label="账户">
        <el-input v-model="form.username" disabled />
      </el-form-item>
      <el-form-item label="用户姓名">
        <el-input v-model="form.realName" />
      </el-form-item>
      <el-form-item label="手机号">
        <el-input v-model="form.phone" />
      </el-form-item>
      <el-form-item label="身份证号">
        <el-input v-model="form.idCard" />
      </el-form-item>
      <el-form-item label="性别">
        <el-radio-group v-model="form.gender">
          <el-radio :value="1">男</el-radio>
          <el-radio :value="2">女</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="电子邮箱">
        <el-input v-model="form.email" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSave">保存修改</el-button>
      </el-form-item>
    </el-form>

    <!-- 余额和会员 -->
    <div class="extra-section">
      <el-divider />
      <div class="balance-section">
        <span class="balance-label">账户余额：</span>
        <span class="balance-amount">¥{{ userStore.balance?.toFixed(2) || '0.00' }}</span>
        <el-button type="primary" size="small" @click="showTopUp = true">充值</el-button>
      </div>
      <div class="member-section">
        <span class="member-label">会员等级：</span>
        <el-tag :type="levelType">{{ userStore.memberLevel || '青铜' }}</el-tag>
        <span class="points-info">积分：{{ userStore.points || 0 }}</span>
        <el-progress :percentage="levelProgress" :color="levelColor" style="margin-top: 8px; max-width: 300px;" />
      </div>
    </div>

    <!-- 充值弹窗 -->
    <el-dialog v-model="showTopUp" title="余额充值" width="400px">
      <el-form-item label="充值金额">
        <el-input-number v-model="topUpAmount" :min="1" :max="10000" />
      </el-form-item>
      <template #footer>
        <el-button @click="showTopUp = false">取消</el-button>
        <el-button type="primary" @click="handleTopUp">确认充值</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getUserInfo } from '../../../api/auth'
import { updateUserProfile, topUpBalance } from '../../../api/userPortal'
import { useUserStore } from '../../../store/user'

const userStore = useUserStore()
const showTopUp = ref(false)
const topUpAmount = ref(100)

const form = ref({
  username: '',
  realName: '',
  phone: '',
  idCard: '',
  gender: 0,
  email: '',
  avatar: ''
})

const levelType = computed(() => {
  const levels = { '青铜': 'info', '白银': '', '黄金': 'warning' }
  return levels[userStore.memberLevel] || 'info'
})

const levelColor = computed(() => {
  const colors = { '青铜': '#CD7F32', '白银': '#C0C0C0', '黄金': '#FFD700' }
  return colors[userStore.memberLevel] || '#CD7F32'
})

const levelProgress = computed(() => {
  const points = userStore.points || 0
  if (points >= 200) return 100
  if (points >= 100) return ((points - 100) / 100) * 100
  return (points / 100) * 100
})

const fetchUserInfo = async () => {
  try {
    const res = await getUserInfo()
    const data = res.data
    form.value = {
      username: data.username,
      realName: data.realName || '',
      phone: data.phone || '',
      idCard: data.idCard || '',
      gender: data.gender || 0,
      email: data.email || '',
      avatar: data.avatar || ''
    }
    userStore.setUserInfo({ ...userStore, ...data })
  } catch (error) {
    console.error('获取用户信息失败:', error)
  }
}

const handleSave = async () => {
  try {
    await updateUserProfile(userStore.userId, form.value)
    ElMessage.success('保存成功')
  } catch (error) {
    console.error('保存失败:', error)
  }
}

const handleTopUp = async () => {
  try {
    await topUpBalance(userStore.userId, topUpAmount.value)
    userStore.balance = (userStore.balance || 0) + topUpAmount.value
    localStorage.setItem('balance', userStore.balance)
    showTopUp.value = false
    ElMessage.success(`充值成功！当前余额：¥${userStore.balance.toFixed(2)}`)
  } catch (error) {
    console.error('充值失败:', error)
  }
}

onMounted(() => fetchUserInfo())
</script>

<style scoped>
.page-title { font-size: 20px; color: #333; margin: 0 0 24px 0; }
.avatar-section { text-align: center; margin-bottom: 24px; }
.extra-section { margin-top: 20px; }
.balance-section, .member-section { margin-bottom: 16px; }
.balance-label, .member-label { font-size: 14px; color: #666; }
.balance-amount { font-size: 20px; font-weight: bold; color: #ff4757; margin-right: 12px; }
.points-info { font-size: 14px; color: #999; margin-left: 12px; }
</style>
