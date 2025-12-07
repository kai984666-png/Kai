import axios from 'axios'
import { API_BASE_URL } from './constants'
import { useUserStore } from '../stores/user'
import router from '../router'

// 创建 axios 实例
const request = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// 请求拦截器
request.interceptors.request.use(
  config => {
    // 从 store 获取 token（如果有）
    const userStore = useUserStore()
    if (userStore.token) {
      config.headers.Authorization = `Bearer ${userStore.token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
request.interceptors.response.use(
  response => {
    const res = response.data
    
    // 如果返回的状态码为200，说明接口请求成功
    if (res.code === 200) {
      return res
    } else {
      // 其他状态码，统一处理
      return Promise.reject(new Error(res.message || '请求失败'))
    }
  },
  error => {
    // 处理 HTTP 错误
    if (error.response) {
      const { status, data } = error.response
      
      switch (status) {
        case 401:
          // 未授权，清除用户信息，跳转到登录页
          const userStore = useUserStore()
          userStore.logout()
          router.push('/login')
          return Promise.reject(new Error('未授权，请重新登录'))
        case 403:
          return Promise.reject(new Error('拒绝访问'))
        case 404:
          return Promise.reject(new Error('请求的资源不存在'))
        case 500:
          return Promise.reject(new Error(data?.message || '服务器错误'))
        default:
          return Promise.reject(new Error(data?.message || `请求失败: ${status}`))
      }
    } else if (error.request) {
      // 请求已发出，但没有收到响应
      return Promise.reject(new Error('网络错误，请检查网络连接'))
    } else {
      // 其他错误
      return Promise.reject(new Error(error.message || '请求失败'))
    }
  }
)

export default request



