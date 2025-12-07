<template>
  <div>
    <Navbar />
    <div class="wishlist-container">
      <h2>我的想看</h2>
      
      <!-- 未登录状态 -->
      <div v-if="!isLoggedIn" class="no-login">
        <p>请先登录查看想看列表</p>
        <router-link to="/login" class="btn btn-primary">去登录</router-link>
      </div>

      <!-- 加载中 -->
      <div v-else-if="loading" class="loading">加载中...</div>

      <!-- 空状态 -->
      <div v-else-if="wishlist.length === 0" class="empty-wishlist">
        <p>您还没有添加任何想看的演出</p>
        <router-link to="/" class="btn btn-primary">去找更多演出</router-link>
      </div>

      <!-- 想看列表 -->
      <div v-else class="wishlist-content">
        <div class="wishlist-list">
          <div
            v-for="item in wishlist"
            :key="item.id"
            class="wishlist-item"
          >
            <img
              :src="item.image"
              :alt="item.title"
              class="wishlist-image"
              @click="goToTicketDetail(item.ticketId)"
            />
            <div class="wishlist-info">
              <h3 class="wishlist-title" @click="goToTicketDetail(item.ticketId)">
                {{ item.title }}
              </h3>
              <p class="wishlist-date">{{ item.date }} | {{ item.location }}</p>
              <p class="wishlist-price">¥{{ item.price }}</p>
              <div class="wishlist-actions">
                <button
                  class="btn wish-btn active"
                  @click="removeFromWishlist(item.ticketId, item.id)"
                  :disabled="removing"
                >
                  {{ removing ? '取消中...' : '取消想看' }}
                </button>
                <button
                  class="btn buy-btn"
                  @click="handleBuy(item.ticketId)"
                >
                  立即购买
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
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { wishlistApi } from '../api'
import Navbar from '../components/Navbar.vue'

const router = useRouter()
const userStore = useUserStore()

const wishlist = ref([])
const loading = ref(false)
const removing = ref(false)

const isLoggedIn = computed(() => userStore.isLoggedIn())

// 加载想看列表
const loadWishlist = async () => {
  if (!isLoggedIn.value) return

  loading.value = true
  try {
    const response = await wishlistApi.getUserWishlist(userStore.user.id)
    if (response.code === 200) {
      wishlist.value = response.data || []
    }
  } catch (error) {
    console.error('加载想看列表失败:', error)
    wishlist.value = []
  } finally {
    loading.value = false
  }
}

// 取消想看
const removeFromWishlist = async (ticketId, wishlistId) => {
  if (!isLoggedIn.value) return

  if (confirm('确定要取消想看吗？')) {
    removing.value = true
    try {
      const response = await wishlistApi.removeWishlist(
        userStore.user.id,
        ticketId
      )
      if (response.code === 200) {
        // 从列表中移除
        wishlist.value = wishlist.value.filter(item => item.id !== wishlistId)
        alert('已取消想看')
      }
    } catch (error) {
      alert(error.message || '取消想看失败')
    } finally {
      removing.value = false
    }
  }
}

// 购买
const handleBuy = async (ticketId) => {
  if (!isLoggedIn.value) {
    alert('请先登录')
    router.push('/login')
    return
  }

  // 确认购买
  if (!confirm('确定要购买该票务吗？')) {
    return
  }

  try {
    const { orderApi } = await import('../api')
    const response = await orderApi.createOrder({
      userId: userStore.user.id,
      ticketId: ticketId
    })
    
    if (response.code === 200) {
      alert('购买成功！')
      router.push('/orders')
    }
  } catch (error) {
    alert(error.message || '购买失败，请重试')
  }
}

// 跳转到票务详情
const goToTicketDetail = (ticketId) => {
  // 可以跳转到详情页（如果后续有详情页）
  router.push('/')
}

// 初始化
onMounted(() => {
  if (isLoggedIn.value) {
    loadWishlist()
  }
})
</script>

<style scoped>
.wishlist-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 30px 20px;
}

.wishlist-container h2 {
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
.empty-wishlist {
  text-align: center;
  padding: 60px 20px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.empty-wishlist p {
  margin-bottom: 20px;
  color: #666;
  font-size: 18px;
}

/* 想看列表 */
.wishlist-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 25px;
}

.wishlist-item {
  background-color: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
}

.wishlist-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
}

.wishlist-image {
  width: 100%;
  height: 180px;
  object-fit: cover;
  cursor: pointer;
}

.wishlist-info {
  padding: 15px;
}

.wishlist-title {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 8px;
  color: #333;
  cursor: pointer;
  transition: color 0.3s;
}

.wishlist-title:hover {
  color: #e74c3c;
}

.wishlist-date {
  color: #666;
  margin-bottom: 5px;
  font-size: 14px;
}

.wishlist-price {
  color: #e74c3c;
  font-weight: 600;
  font-size: 18px;
  margin-bottom: 15px;
}

.wishlist-actions {
  display: flex;
  justify-content: space-between;
  gap: 10px;
}

.wishlist-actions .btn {
  padding: 8px 15px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-weight: 500;
  transition: background-color 0.3s;
  font-size: 14px;
  flex: 1;
}

.wish-btn {
  background-color: #e74c3c;
  color: white;
}

.wish-btn:hover:not(:disabled) {
  background-color: #c0392b;
}

.wish-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.buy-btn {
  background-color: #e74c3c;
  color: white;
}

.buy-btn:hover {
  background-color: #c0392b;
}

/* 响应式 */
@media (max-width: 768px) {
  .wishlist-list {
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
    gap: 15px;
  }
}
</style>
