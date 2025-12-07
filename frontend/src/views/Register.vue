<template>
  <div>
    <Navbar />
    <div class="register-container">
      <div class="register-card">
        <h2>用户注册</h2>
        <form @submit.prevent="handleRegister">
          <!-- 用户名 -->
          <div class="form-group">
            <label for="username">用户名 *</label>
            <input
              type="text"
              id="username"
              v-model="formData.username"
              placeholder="请输入用户名"
              required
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
            />
          </div>

          <!-- 手机号 -->
          <div class="form-group">
            <label for="phone">手机号 *</label>
            <input
              type="tel"
              id="phone"
              v-model="formData.phone"
              placeholder="请输入11位手机号"
              pattern="[0-9]{11}"
              maxlength="11"
              required
            />
          </div>

          <!-- 性别选择 -->
          <div class="form-group">
            <label>性别 *</label>
            <div class="gender-options">
              <label
                v-for="option in GENDER_OPTIONS"
                :key="option.value"
                class="gender-option"
              >
                <input
                  type="radio"
                  name="gender"
                  :value="option.value"
                  v-model="formData.gender"
                  required
                />
                <span>{{ option.label }}</span>
              </label>
            </div>
          </div>

          <!-- 头像上传 -->
          <div class="form-group">
            <label>头像</label>
            <div class="avatar-upload-container">
              <input
                type="file"
                id="avatar-upload"
                ref="avatarInput"
                accept="image/*"
                @change="handleAvatarChange"
                class="avatar-input"
              />
              <div
                class="avatar-preview"
                @click="triggerAvatarUpload"
                :class="{ 'has-image': avatarPreview }"
              >
                <img v-if="avatarPreview" :src="avatarPreview" alt="头像预览" />
                <span v-else>选择头像</span>
              </div>
            </div>
          </div>

          <!-- 感兴趣的票类 -->
          <div class="form-group">
            <label>感兴趣的票类</label>
            <div class="interest-checkboxes">
              <label
                v-for="option in INTEREST_OPTIONS"
                :key="option.value"
                class="interest-checkbox"
              >
                <input
                  type="checkbox"
                  :value="option.value"
                  v-model="formData.interests"
                />
                <span>{{ option.label }}</span>
              </label>
            </div>
          </div>

          <!-- 错误提示 -->
          <div v-if="errorMessage" class="error-message">
            {{ errorMessage }}
          </div>

          <!-- 提交按钮 -->
          <div class="form-buttons">
            <button type="submit" class="btn btn-primary" :disabled="loading">
              {{ loading ? '注册中...' : '注册' }}
            </button>
            <button type="button" class="btn btn-secondary" @click="resetForm">
              重置
            </button>
          </div>

          <!-- 登录链接 -->
          <div class="login-link">
            <span>已有账号？</span>
            <router-link to="/login">立即登录</router-link>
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
import { GENDER_OPTIONS, INTEREST_OPTIONS } from '../utils/constants'
import Navbar from '../components/Navbar.vue'

const router = useRouter()

// 表单数据
const formData = reactive({
  username: '',
  password: '',
  phone: '',
  gender: 'male',
  interests: []
})

// 头像相关
const avatarInput = ref(null)
const avatarFile = ref(null)
const avatarPreview = ref(null)

// 状态
const loading = ref(false)
const errorMessage = ref('')

// 触发头像上传
const triggerAvatarUpload = () => {
  avatarInput.value?.click()
}

// 处理头像选择
const handleAvatarChange = (e) => {
  const file = e.target.files[0]
  if (file) {
    // 验证文件类型
    if (!file.type.startsWith('image/')) {
      errorMessage.value = '请选择图片文件'
      return
    }
    // 验证文件大小（10MB）
    if (file.size > 10 * 1024 * 1024) {
      errorMessage.value = '图片大小不能超过10MB'
      return
    }
    avatarFile.value = file
    // 预览头像
    const reader = new FileReader()
    reader.onload = (e) => {
      avatarPreview.value = e.target.result
    }
    reader.readAsDataURL(file)
    errorMessage.value = ''
  }
}

// 重置表单
const resetForm = () => {
  formData.username = ''
  formData.password = ''
  formData.phone = ''
  formData.gender = 'male'
  formData.interests = []
  avatarFile.value = null
  avatarPreview.value = null
  errorMessage.value = ''
  if (avatarInput.value) {
    avatarInput.value.value = ''
  }
}

// 处理注册
const handleRegister = async () => {
  errorMessage.value = ''
  
  // 验证手机号格式
  const phoneRegex = /^1[3-9]\d{9}$/
  if (!phoneRegex.test(formData.phone)) {
    errorMessage.value = '请输入正确的手机号'
    return
  }

  loading.value = true

  try {
    // 创建FormData
    const formDataToSend = new FormData()
    formDataToSend.append('username', formData.username)
    formDataToSend.append('password', formData.password)
    formDataToSend.append('phone', formData.phone)
    formDataToSend.append('gender', formData.gender)
    
    // 添加头像
    if (avatarFile.value) {
      formDataToSend.append('avatar', avatarFile.value)
    }
    
    // 添加兴趣（数组）
    formData.interests.forEach(interest => {
      formDataToSend.append('interests', interest)
    })

    // 调用注册API
    const response = await userApi.register(formDataToSend)
    
    if (response.code === 200) {
      alert('注册成功！')
      // 跳转到登录页
      router.push('/login')
    }
  } catch (error) {
    errorMessage.value = error.message || '注册失败，请重试'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.register-container {
  min-height: calc(100vh - 70px);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 30px 20px;
  background-color: #f8f9fa;
}

.register-card {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 40px;
  width: 100%;
  max-width: 500px;
}

.register-card h2 {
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

.form-group input[type="text"],
.form-group input[type="password"],
.form-group input[type="tel"] {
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

/* 性别选择 */
.gender-options {
  display: flex;
  gap: 20px;
  margin-top: 8px;
}

.gender-option {
  display: flex;
  align-items: center;
  cursor: pointer;
  font-weight: normal;
}

.gender-option input[type="radio"] {
  width: auto;
  margin-right: 8px;
  cursor: pointer;
}

/* 头像上传 */
.avatar-upload-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 15px;
}

.avatar-input {
  display: none;
}

.avatar-preview {
  width: 100px;
  height: 100px;
  border: 2px dashed #ddd;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  overflow: hidden;
  background-color: #f8f9fa;
  transition: all 0.3s;
}

.avatar-preview:hover {
  border-color: #e74c3c;
  background-color: #f5f5f5;
}

.avatar-preview.has-image {
  border-style: solid;
}

.avatar-preview img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.avatar-preview span {
  color: #666;
  font-size: 14px;
}

/* 兴趣选择 */
.interest-checkboxes {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(120px, 1fr));
  gap: 10px;
  margin-top: 8px;
}

.interest-checkbox {
  display: flex;
  align-items: center;
  font-weight: normal;
  cursor: pointer;
}

.interest-checkbox input[type="checkbox"] {
  width: auto;
  margin-right: 8px;
  cursor: pointer;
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
  display: flex;
  gap: 15px;
  margin-top: 30px;
}

.form-buttons .btn {
  flex: 1;
  padding: 12px;
  font-size: 16px;
}

.form-buttons .btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

/* 登录链接 */
.login-link {
  text-align: center;
  margin-top: 20px;
  color: #666;
}

.login-link a {
  color: #e74c3c;
  text-decoration: none;
  margin-left: 5px;
}

.login-link a:hover {
  text-decoration: underline;
}

/* 响应式 */
@media (max-width: 768px) {
  .register-card {
    padding: 30px 20px;
  }

  .gender-options {
    flex-direction: column;
    gap: 10px;
  }

  .interest-checkboxes {
    grid-template-columns: repeat(2, 1fr);
  }

  .form-buttons {
    flex-direction: column;
  }
}
</style>
