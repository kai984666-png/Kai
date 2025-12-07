<template>
  <div>
    <Navbar />
    <div class="login-container">
      <div class="login-card">
        <h2>用户登录</h2>
        <form @submit.prevent="handleLogin">
          <!-- 用户名 -->
          <div class="form-group">
            <label for="username">用户名 *</label>
            <input
              type="text"
              id="username"
              v-model="formData.username"
              placeholder="请输入用户名"
              required
              autocomplete="username"
            />
          </div>

          <!-- 密码 -->
          <div class="form-group">
            <label for="password">密码 *</label>
            <input
              type="password"
              id="password"
              v-model="formData.password"
              placeholder="请输入密码"
              required
              autocomplete="current-password"
            />
          </div>

          <!-- 错误提示 -->
          <div v-if="errorMessage" class="error-message">
            {{ errorMessage }}
          </div>

          <!-- 提交按钮 -->
          <div class="form-buttons">
            <button type="submit" class="btn btn-primary" :disabled="loading">
              {{ loading ? '登录中...' : '登录' }}
            </button>
          </div>

          <!-- 注册链接 -->
          <div class="register-link">
            <span>还没有账号？</span>
            <router-link to="/register">立即注册</router-link>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { userApi } from '../api'
import { useUserStore } from '../stores/user'
import Navbar from '../components/Navbar.vue'

const router = useRouter()
const userStore = useUserStore()

// 表单数据
const formData = reactive({
  username: '',
  password: ''
})

// 状态
const loading = ref(false)
const errorMessage = ref('')

// 处理登录
const handleLogin = async () => {
  errorMessage.value = ''

  // 基本验证
  if (!formData.username.trim()) {
    errorMessage.value = '请输入用户名'
    return
  }

  if (!formData.password) {
    errorMessage.value = '请输入密码'
    return
  }

  loading.value = true

  try {
    // 调用登录API
    const response = await userApi.login({
      username: formData.username.trim(),
      password: formData.password
    })

    if (response.code === 200 && response.data) {
      // 保存用户信息到store
      userStore.login(response.data)
      
      // 提示成功
      alert('登录成功！')
      
      // 跳转到首页
      router.push('/')
    } else {
      errorMessage.value = response.message || '登录失败，请重试'
    }
  } catch (error) {
    errorMessage.value = error.message || '登录失败，请检查用户名和密码'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  min-height: calc(100vh - 70px);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 30px 20px;
  background-color: #f8f9fa;
}

.login-card {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 40px;
  width: 100%;
  max-width: 400px;
}

.login-card h2 {
  text-align: center;
  margin-bottom: 30px;
  color: #333;
  font-size: 24px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #333;
}

.form-group input {
  width: 100%;
  padding: 12px 15px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
  transition: border-color 0.3s;
}

.form-group input:focus {
  outline: none;
  border-color: #e74c3c;
}

/* 错误提示 */
.error-message {
  color: #e74c3c;
  font-size: 14px;
  margin-bottom: 15px;
  padding: 10px;
  background-color: #fee;
  border-radius: 4px;
  border: 1px solid #e74c3c;
}

/* 按钮组 */
.form-buttons {
  margin-top: 30px;
}

.form-buttons .btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
}

.form-buttons .btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

/* 注册链接 */
.register-link {
  text-align: center;
  margin-top: 20px;
  color: #666;
}

.register-link a {
  color: #e74c3c;
  text-decoration: none;
  margin-left: 5px;
}

.register-link a:hover {
  text-decoration: underline;
}

/* 响应式 */
@media (max-width: 768px) {
  .login-card {
    padding: 30px 20px;
  }
}
</style>
