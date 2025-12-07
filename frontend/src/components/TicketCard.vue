<template>
  <div class="ticket-card">
    <img :src="ticket.image" :alt="ticket.title" class="ticket-image" />
    <div class="ticket-info">
      <h3 class="ticket-title">{{ ticket.title }}</h3>
      <p class="ticket-date">{{ ticket.date }} | {{ ticket.location }}</p>
      <p class="ticket-price">¥{{ ticket.price }}</p>
      <div class="ticket-actions">
        <button
          class="wish-btn"
          :class="{ active: isWishlisted }"
          @click="handleWishlist"
          :disabled="!isLoggedIn"
        >
          {{ isWishlisted ? '取消想看' : '想看' }}
        </button>
        <button class="buy-btn" @click="handleBuy" :disabled="loading">
          {{ loading ? '购买中...' : '立即购买' }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { wishlistApi } from '../api'

const props = defineProps({
  ticket: {
    type: Object,
    required: true
  }
})

const router = useRouter()
const userStore = useUserStore()

const isWishlisted = ref(false)
const loading = ref(false)

const isLoggedIn = computed(() => userStore.isLoggedIn())

// 检查是否已收藏
const checkWishlist = async () => {
  if (!isLoggedIn.value) return
  
  try {
    const response = await wishlistApi.checkWishlist(
      userStore.user.id,
      props.ticket.id
    )
    if (response.code === 200) {
      isWishlisted.value = response.data.isWishlisted
    }
  } catch (error) {
    console.error('检查想看状态失败:', error)
  }
}

// 处理想看
const handleWishlist = async () => {
  if (!isLoggedIn.value) {
    alert('请先登录')
    router.push('/login')
    return
  }

  if (loading.value) return
  loading.value = true

  try {
    const response = await wishlistApi.toggleWishlist(
      userStore.user.id,
      props.ticket.id
    )
    if (response.code === 200) {
      isWishlisted.value = response.data.isWishlisted
    }
  } catch (error) {
    alert(error.message || '操作失败')
  } finally {
    loading.value = false
  }
}

// 处理购买
const handleBuy = async () => {
  if (!isLoggedIn.value) {
    alert('请先登录')
    router.push('/login')
    return
  }

  if (loading.value) return
  
  // 确认购买
  if (!confirm(`确定要购买《${props.ticket.title}》吗？\n价格：¥${props.ticket.price}`)) {
    return
  }

  loading.value = true
  try {
    const { orderApi } = await import('../api')
    const response = await orderApi.createOrder({
      userId: userStore.user.id,
      ticketId: props.ticket.id
    })
    
    if (response.code === 200) {
      alert('购买成功！')
      // 可以跳转到订单页面
      router.push('/orders')
    }
  } catch (error) {
    alert(error.message || '购买失败，请重试')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  checkWishlist()
})
</script>

<style scoped>
.ticket-card {
  background-color: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
}

.ticket-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
}

.ticket-image {
  width: 100%;
  height: 180px;
  object-fit: cover;
}

.ticket-info {
  padding: 15px;
}

.ticket-title {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 8px;
  color: #333;
}

.ticket-date {
  color: #666;
  margin-bottom: 5px;
  font-size: 14px;
}

.ticket-price {
  color: #e74c3c;
  font-weight: 600;
  font-size: 18px;
  margin-bottom: 15px;
}

.ticket-actions {
  display: flex;
  justify-content: space-between;
  gap: 10px;
}

.wish-btn,
.buy-btn {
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
  background-color: #f8f9fa;
  color: #333;
  border: 1px solid #ddd;
}

.wish-btn:hover {
  background-color: #e9ecef;
}

.wish-btn.active {
  background-color: #e74c3c;
  color: white;
  border-color: #e74c3c;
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
</style>

