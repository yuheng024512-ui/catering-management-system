import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userId = ref(localStorage.getItem('userId') || '')
  const username = ref(localStorage.getItem('username') || '')
  const role = ref(Number(localStorage.getItem('role')) || 0)
  const realName = ref(localStorage.getItem('realName') || '')
  const avatar = ref(localStorage.getItem('avatar') || '')
  const balance = ref(Number(localStorage.getItem('balance')) || 0)
  const points = ref(Number(localStorage.getItem('points')) || 0)
  const memberLevel = ref(localStorage.getItem('memberLevel') || '青铜')

  function setUserInfo(data) {
    token.value = data.token
    userId.value = data.userId
    username.value = data.username
    role.value = data.role
    realName.value = data.realName || ''
    avatar.value = data.avatar || ''
    balance.value = data.balance || 0
    points.value = data.points || 0
    memberLevel.value = data.memberLevel || '青铜'

    localStorage.setItem('token', data.token)
    localStorage.setItem('userId', data.userId)
    localStorage.setItem('username', data.username)
    localStorage.setItem('role', data.role)
    localStorage.setItem('realName', data.realName || '')
    localStorage.setItem('avatar', data.avatar || '')
    localStorage.setItem('balance', data.balance || 0)
    localStorage.setItem('points', data.points || 0)
    localStorage.setItem('memberLevel', data.memberLevel || '青铜')
  }

  function logout() {
    token.value = ''
    userId.value = ''
    username.value = ''
    role.value = 0
    realName.value = ''
    avatar.value = ''
    balance.value = 0
    points.value = 0
    memberLevel.value = '青铜'

    localStorage.removeItem('token')
    localStorage.removeItem('userId')
    localStorage.removeItem('username')
    localStorage.removeItem('role')
    localStorage.removeItem('realName')
    localStorage.removeItem('avatar')
    localStorage.removeItem('balance')
    localStorage.removeItem('points')
    localStorage.removeItem('memberLevel')
  }

  return {
    token,
    userId,
    username,
    role,
    realName,
    avatar,
    balance,
    points,
    memberLevel,
    setUserInfo,
    logout
  }
})
