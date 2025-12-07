import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
  const user = ref(null)
  const token = ref(localStorage.getItem('token') || null)

  // 登录
  function login(userData) {
    user.value = userData
    if (userData.id) {
      localStorage.setItem('user', JSON.stringify(userData))
    }
  }

  // 退出登录
  function logout() {
    user.value = null
    token.value = null
    localStorage.removeItem('user')
    localStorage.removeItem('token')
  }

  // 初始化用户信息
  function initUser() {
    const savedUser = localStorage.getItem('user')
    if (savedUser) {
      user.value = JSON.parse(savedUser)
    }
  }

  // 是否已登录
  const isLoggedIn = () => {
    return user.value !== null
  }

  return {
    user,
    token,
    login,
    logout,
    initUser,
    isLoggedIn
  }
})



