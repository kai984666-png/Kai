<template>
  <div>
    <Navbar />
    <div class="orders-container">
      <h2>我的票夹</h2>
      
      <!-- 未登录状态 -->
      <div v-if="!isLoggedIn" class="no-login">
        <p>请先登录查看票夹</p>
        <router-link to="/login" class="btn btn-primary">去登录</router-link>
      </div>

      <!-- 加载中 -->
      <div v-else-if="loading" class="loading">加载中...</div>

      <!-- 空状态 -->
      <div v-else-if="orders.length === 0" class="empty-orders">
        <p>您还没有购买任何票务</p>
        <router-link to="/" class="btn btn-primary">去购买</router-link>
      </div>

      <!-- 订单列表 -->
      <div v-else class="orders-list">
        <div
          v-for="order in orders"
          :key="order.id"
          class="order-item"
        >
          <div class="order-header">
            <div class="order-image">
              <img :src="order.image" :alt="order.title" />
            </div>
            <div class="order-main-info">
              <h3 class="order-title">{{ order.title }}</h3>
              <p class="order-category">{{ getCategoryLabel(order.category) }}</p>
              <p class="order-date-location">
                <span class="icon">📅</span> {{ order.date }} | 
                <span class="icon">📍</span> {{ order.location }}
              </p>
            </div>
            <div class="order-status">
              <span class="status-badge" :class="getStatusClass(order.status)">
                {{ order.status }}
              </span>
            </div>
          </div>
          
          <div class="order-details">
            <div class="detail-row">
              <span class="detail-label">订单号：</span>
              <span class="detail-value">#{{ order.id }}</span>
            </div>
            <div class="detail-row">
              <span class="detail-label">购买日期：</span>
              <span class="detail-value">{{ order.purchaseDate }}</span>
            </div>
            <div class="detail-row">
              <span class="detail-label">座位信息：</span>
              <span class="detail-value seat-info">{{ order.seat || '未分配' }}</span>
            </div>
            <div class="detail-row price-row">
              <span class="detail-label">订单金额：</span>
              <span class="detail-value price">¥{{ order.price }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { orderApi } from '../api'
import { TICKET_CATEGORIES } from '../utils/constants'
import Navbar from '../components/Navbar.vue'

const router = useRouter()
const userStore = useUserStore()

const orders = ref([])
const loading = ref(false)

const isLoggedIn = computed(() => userStore.isLoggedIn())

// 获取分类标签
const getCategoryLabel = (category) => {
  const categoryObj = TICKET_CATEGORIES.find(cat => cat.value === category)
  return categoryObj ? categoryObj.label : category
}

// 获取状态样式类
const getStatusClass = (status) => {
  const statusMap = {
    '已购买': 'status-success',
    '已使用': 'status-used',
    '已退款': 'status-refund',
    '已取消': 'status-cancelled'
  }
  return statusMap[status] || 'status-default'
}

// 加载订单列表
const loadOrders = async () => {
  if (!isLoggedIn.value) return

  loading.value = true
  try {
    const response = await orderApi.getUserOrders(userStore.user.id)
    if (response.code === 200) {
      orders.value = response.data || []
    }
  } catch (error) {
    console.error('加载订单列表失败:', error)
    orders.value = []
  } finally {
    loading.value = false
  }
}

// 初始化
onMounted(() => {
  if (isLoggedIn.value) {
    loadOrders()
  }
})
</script>

<style scoped>
.orders-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 30px 20px;
}

.orders-container h2 {
  margin-bottom: 30px;
  font-weight: 600;
  color: #333;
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

/* 加载和空状态 */
.loading,
.empty-orders {
  text-align: center;
  padding: 60px 20px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.empty-orders p {
  margin-bottom: 20px;
  color: #666;
  font-size: 18px;
}

/* 订单列表 */
.orders-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.order-item {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 20px;
  transition: box-shadow 0.3s;
}

.order-item:hover {
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
}

/* 订单头部 */
.order-header {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
}

.order-image {
  flex-shrink: 0;
  width: 120px;
  height: 120px;
  border-radius: 8px;
  overflow: hidden;
}

.order-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.order-main-info {
  flex: 1;
}

.order-title {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 8px;
  color: #333;
}

.order-category {
  color: #666;
  font-size: 14px;
  margin-bottom: 8px;
}

.order-date-location {
  color: #666;
  font-size: 14px;
  display: flex;
  align-items: center;
  gap: 8px;
}

.order-date-location .icon {
  font-size: 16px;
}

.order-status {
  flex-shrink: 0;
  display: flex;
  align-items: flex-start;
}

.status-badge {
  padding: 6px 12px;
  border-radius: 4px;
  font-size: 14px;
  font-weight: 500;
}

.status-success {
  background-color: #d4edda;
  color: #155724;
}

.status-used {
  background-color: #d1ecf1;
  color: #0c5460;
}

.status-refund {
  background-color: #fff3cd;
  color: #856404;
}

.status-cancelled {
  background-color: #f8d7da;
  color: #721c24;
}

.status-default {
  background-color: #e2e3e5;
  color: #383d41;
}

/* 订单详情 */
.order-details {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 15px;
}

.detail-row {
  display: flex;
  align-items: center;
}

.detail-label {
  color: #666;
  font-size: 14px;
  margin-right: 8px;
}

.detail-value {
  color: #333;
  font-size: 14px;
  font-weight: 500;
}

.seat-info {
  color: #e74c3c;
  font-weight: 600;
}

.price-row {
  grid-column: 1 / -1;
  justify-content: flex-end;
  padding-top: 10px;
  border-top: 1px solid #eee;
}

.price {
  font-size: 20px;
  color: #e74c3c;
  font-weight: 600;
}

/* 响应式 */
@media (max-width: 768px) {
  .order-header {
    flex-direction: column;
  }

  .order-image {
    width: 100%;
    height: 200px;
  }

  .order-status {
    align-self: flex-end;
  }

  .order-details {
    grid-template-columns: 1fr;
  }

  .price-row {
    grid-column: 1;
  }
}
</style>
