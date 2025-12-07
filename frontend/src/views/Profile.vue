<template>
  <div>
    <Navbar />
    <div class="profile-container">
      <!-- 未登录状态 -->
      <div v-if="!isLoggedIn" class="no-login">
        <p>请先登录查看个人中心</p>
        <router-link to="/login" class="btn btn-primary">去登录</router-link>
      </div>

      <!-- 已登录状态 -->
      <div v-else class="profile-content">
        <!-- 用户信息区域 -->
        <div class="profile-section">
          <div class="profile-header">
            <div class="profile-avatar-section">
              <img
                :src="getAvatarUrl(user.avatar)"
                alt="用户头像"
                class="profile-avatar"
              />
              <p><strong>{{ user.username }}</strong></p>
            </div>
            <button class="btn btn-secondary" @click="handleLogout">退出登录</button>
          </div>

          <h2>个人信息</h2>
          <div class="profile-info">
            <div class="info-item">
              <span class="info-label">用户名：</span>
              <span class="info-value">{{ user.username }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">手机号：</span>
              <span class="info-value">{{ user.phone }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">性别：</span>
              <span class="info-value">{{ getGenderLabel(user.gender) }}</span>
            </div>
          </div>
        </div>

        <!-- 观演人管理 -->
        <div class="profile-section">
          <h2>观演人管理</h2>
          
          <!-- 添加观演人表单 -->
          <form @submit.prevent="handleAddViewer" class="viewer-form">
            <div class="form-row">
              <div class="form-group">
                <label>姓名 *</label>
                <input
                  type="text"
                  v-model="viewerForm.name"
                  placeholder="请输入姓名"
                  required
                />
              </div>
              <div class="form-group">
                <label>身份证号 *</label>
                <input
                  type="text"
                  v-model="viewerForm.idCard"
                  placeholder="请输入18位身份证号"
                  maxlength="18"
                  required
                />
              </div>
              <div class="form-group">
                <button type="submit" class="btn btn-primary" :disabled="viewerLoading">
                  {{ viewerLoading ? '添加中...' : '添加观演人' }}
                </button>
              </div>
            </div>
          </form>

          <!-- 观演人列表 -->
          <div v-if="viewers.length === 0" class="empty-list">
            暂无观演人
          </div>
          <div v-else class="viewer-list">
            <div
              v-for="viewer in viewers"
              :key="viewer.id"
              class="viewer-item"
            >
              <div class="viewer-info">
                <p><strong>{{ viewer.name }}</strong></p>
                <p>{{ viewer.idCard }}</p>
              </div>
              <button
                class="btn btn-secondary btn-small"
                @click="handleDeleteViewer(viewer.id)"
                :disabled="viewerLoading"
              >
                删除
              </button>
            </div>
          </div>
        </div>

        <!-- 地址管理 -->
        <div class="profile-section">
          <h2>收货地址管理</h2>
          
          <!-- 添加地址表单 -->
          <form @submit.prevent="handleAddAddress" class="address-form">
            <div class="form-group">
              <label>详细地址 *</label>
              <input
                type="text"
                v-model="addressForm.detail"
                placeholder="请输入详细地址"
                required
              />
            </div>
            <div class="form-row">
              <div class="form-group">
                <label>收件人 *</label>
                <input
                  type="text"
                  v-model="addressForm.recipientName"
                  placeholder="请输入收件人姓名"
                  required
                />
              </div>
              <div class="form-group">
                <label>联系电话 *</label>
                <input
                  type="tel"
                  v-model="addressForm.recipientPhone"
                  placeholder="请输入11位手机号"
                  pattern="[0-9]{11}"
                  maxlength="11"
                  required
                />
              </div>
            </div>
            <div class="form-group">
              <label>
                <input
                  type="checkbox"
                  v-model="addressForm.isDefault"
                />
                设为默认地址
              </label>
            </div>
            <div class="form-group">
              <button type="submit" class="btn btn-primary" :disabled="addressLoading">
                {{ addressLoading ? '添加中...' : '添加地址' }}
              </button>
            </div>
          </form>

          <!-- 地址列表 -->
          <div v-if="addresses.length === 0" class="empty-list">
            暂无收货地址
          </div>
          <div v-else class="address-list">
            <div
              v-for="address in addresses"
              :key="address.id"
              class="address-item"
            >
              <div class="address-info">
                <p>
                  <strong>{{ address.recipientName }}</strong>
                  {{ address.recipientPhone }}
                  <span v-if="address.isDefault" class="default-tag">默认</span>
                </p>
                <p>{{ address.detail }}</p>
              </div>
              <div class="address-actions">
                <button
                  v-if="!address.isDefault"
                  class="btn btn-outline btn-small"
                  @click="handleSetDefaultAddress(address.id)"
                  :disabled="addressLoading"
                >
                  设为默认
                </button>
                <button
                  class="btn btn-secondary btn-small"
                  @click="handleDeleteAddress(address.id)"
                  :disabled="addressLoading"
                >
                  删除
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { viewerApi, addressApi } from '../api'
import { GENDER_OPTIONS } from '../utils/constants'
import { getImageUrl } from '../utils/image'
import Navbar from '../components/Navbar.vue'

const router = useRouter()
const userStore = useUserStore()

const user = computed(() => userStore.user)
const isLoggedIn = computed(() => userStore.isLoggedIn())

// 观演人相关
const viewers = ref([])
const viewerLoading = ref(false)
const viewerForm = reactive({
  name: '',
  idCard: ''
})

// 地址相关
const addresses = ref([])
const addressLoading = ref(false)
const addressForm = reactive({
  detail: '',
  recipientName: '',
  recipientPhone: '',
  isDefault: false
})

// 获取性别标签
const getGenderLabel = (gender) => {
  const genderObj = GENDER_OPTIONS.find(g => g.value === gender)
  return genderObj ? genderObj.label : gender
}

// 获取头像URL
const getAvatarUrl = (avatar) => {
  return getImageUrl(avatar)
}

// 退出登录
const handleLogout = () => {
  if (confirm('确定要退出登录吗？')) {
    userStore.logout()
    router.push('/login')
  }
}

// 加载观演人列表
const loadViewers = async () => {
  if (!isLoggedIn.value) return
  try {
    const response = await viewerApi.getUserViewers(user.value.id)
    if (response.code === 200) {
      viewers.value = response.data || []
    }
  } catch (error) {
    console.error('加载观演人列表失败:', error)
  }
}

// 添加观演人
const handleAddViewer = async () => {
  viewerLoading.value = true
  try {
    const response = await viewerApi.addViewer({
      userId: user.value.id,
      name: viewerForm.name,
      idCard: viewerForm.idCard
    })
    if (response.code === 200) {
      alert('添加观演人成功')
      viewerForm.name = ''
      viewerForm.idCard = ''
      loadViewers()
    }
  } catch (error) {
    alert(error.message || '添加观演人失败')
  } finally {
    viewerLoading.value = false
  }
}

// 删除观演人
const handleDeleteViewer = async (id) => {
  if (!confirm('确定要删除该观演人吗？')) return
  
  viewerLoading.value = true
  try {
    const response = await viewerApi.deleteViewer(id)
    if (response.code === 200) {
      alert('删除成功')
      loadViewers()
    }
  } catch (error) {
    alert(error.message || '删除失败')
  } finally {
    viewerLoading.value = false
  }
}

// 加载地址列表
const loadAddresses = async () => {
  if (!isLoggedIn.value) return
  try {
    const response = await addressApi.getUserAddresses(user.value.id)
    if (response.code === 200) {
      addresses.value = response.data || []
    }
  } catch (error) {
    console.error('加载地址列表失败:', error)
  }
}

// 添加地址
const handleAddAddress = async () => {
  addressLoading.value = true
  try {
    const response = await addressApi.addAddress({
      userId: user.value.id,
      detail: addressForm.detail,
      recipientName: addressForm.recipientName,
      recipientPhone: addressForm.recipientPhone,
      isDefault: addressForm.isDefault
    })
    if (response.code === 200) {
      alert('添加地址成功')
      addressForm.detail = ''
      addressForm.recipientName = ''
      addressForm.recipientPhone = ''
      addressForm.isDefault = false
      loadAddresses()
    }
  } catch (error) {
    alert(error.message || '添加地址失败')
  } finally {
    addressLoading.value = false
  }
}

// 设置默认地址
const handleSetDefaultAddress = async (id) => {
  addressLoading.value = true
  try {
    const response = await addressApi.setDefaultAddress(user.value.id, id)
    if (response.code === 200) {
      alert('设置默认地址成功')
      loadAddresses()
    }
  } catch (error) {
    alert(error.message || '设置失败')
  } finally {
    addressLoading.value = false
  }
}

// 删除地址
const handleDeleteAddress = async (id) => {
  if (!confirm('确定要删除该地址吗？')) return
  
  addressLoading.value = true
  try {
    const response = await addressApi.deleteAddress(id)
    if (response.code === 200) {
      alert('删除成功')
      loadAddresses()
    }
  } catch (error) {
    alert(error.message || '删除失败')
  } finally {
    addressLoading.value = false
  }
}

// 初始化
onMounted(() => {
  if (isLoggedIn.value) {
    loadViewers()
    loadAddresses()
  }
})
</script>

<style scoped>
.profile-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 30px 20px;
}

/* 未登录状态 */
.no-login {
  text-align: center;
  padding: 60px 20px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.no-login p {
  margin-bottom: 20px;
  color: #666;
  font-size: 18px;
}

/* 个人中心内容 */
.profile-content {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.profile-section {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  padding: 30px;
}

.profile-section h2 {
  margin-bottom: 20px;
  font-weight: 600;
  color: #333;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}

/* 用户信息头部 */
.profile-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.profile-avatar-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 15px;
}

.profile-avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  object-fit: cover;
  border: 3px solid #e74c3c;
}

.profile-info {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.info-item {
  display: flex;
  align-items: center;
}

.info-label {
  color: #666;
  font-weight: 500;
  min-width: 80px;
}

.info-value {
  color: #333;
}

/* 表单样式 */
.viewer-form,
.address-form {
  margin-bottom: 20px;
  padding: 20px;
  background-color: #f8f9fa;
  border-radius: 8px;
}

.form-row {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 15px;
  margin-bottom: 15px;
}

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #333;
}

.form-group input[type="text"],
.form-group input[type="tel"] {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-group input:focus {
  outline: none;
  border-color: #e74c3c;
}

.form-group input[type="checkbox"] {
  width: auto;
  margin-right: 8px;
}

/* 列表样式 */
.empty-list {
  text-align: center;
  padding: 40px;
  color: #666;
  font-size: 14px;
}

.viewer-list,
.address-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.viewer-item,
.address-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px;
  border: 1px solid #eee;
  border-radius: 4px;
  background-color: #f8f9fa;
}

.viewer-info,
.address-info {
  flex: 1;
}

.viewer-info p,
.address-info p {
  margin-bottom: 5px;
  color: #333;
}

.viewer-info p:last-child,
.address-info p:last-child {
  margin-bottom: 0;
  color: #666;
  font-size: 14px;
}

.default-tag {
  display: inline-block;
  padding: 2px 8px;
  background-color: #e74c3c;
  color: white;
  border-radius: 4px;
  font-size: 12px;
  margin-left: 10px;
}

.address-actions {
  display: flex;
  gap: 10px;
}

.btn-small {
  padding: 6px 12px;
  font-size: 14px;
}

/* 响应式 */
@media (max-width: 768px) {
  .profile-header {
    flex-direction: column;
    gap: 20px;
  }

  .form-row {
    grid-template-columns: 1fr;
  }

  .viewer-item,
  .address-item {
    flex-direction: column;
    align-items: flex-start;
    gap: 15px;
  }

  .address-actions {
    width: 100%;
    justify-content: flex-end;
  }
}
</style>
