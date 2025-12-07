<template>
  <div>
    <Navbar />
    <div class="home-container">
      <!-- 搜索区域 -->
      <div class="search-container">
        <input
          type="text"
          v-model="searchKeyword"
          placeholder="搜索演出、票务..."
          class="search-input"
          @keyup.enter="handleSearch"
        />
        <button class="search-btn" @click="handleSearch">搜索</button>
      </div>

      <!-- 分类筛选 -->
      <div class="category-container">
        <h2>票务分类</h2>
        <div class="categories">
          <div
            v-for="category in TICKET_CATEGORIES"
            :key="category.value"
            class="category-item"
            :class="{ active: selectedCategory === category.value }"
            @click="selectCategory(category.value)"
          >
            {{ category.label }}
          </div>
        </div>
      </div>

      <!-- 热门推荐 -->
      <div class="hot-container" v-if="hotTickets.length > 0">
        <h2>热门推荐</h2>
        <div class="hot-tickets">
          <TicketCard
            v-for="ticket in hotTickets"
            :key="ticket.id"
            :ticket="ticket"
          />
        </div>
      </div>

      <!-- 今日秒杀 -->
      <div class="flash-sale-container" v-if="flashSaleTickets.length > 0">
        <h2>
          今日秒杀
          <span class="countdown">倒计时: {{ countdown }}</span>
        </h2>
        <div class="flash-sale-tickets">
          <TicketCard
            v-for="ticket in flashSaleTickets"
            :key="ticket.id"
            :ticket="ticket"
          />
        </div>
      </div>

      <!-- 票务列表 -->
      <div class="tickets-container">
        <h2>票务列表</h2>
        <div v-if="loading" class="loading">加载中...</div>
        <div v-else-if="tickets.length === 0" class="no-tickets">
          暂无相关票务
        </div>
        <div v-else class="tickets-list">
          <TicketCard
            v-for="ticket in tickets"
            :key="ticket.id"
            :ticket="ticket"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { ticketApi } from '../api'
import { TICKET_CATEGORIES } from '../utils/constants'
import Navbar from '../components/Navbar.vue'
import TicketCard from '../components/TicketCard.vue'

// 搜索关键词
const searchKeyword = ref('')
// 选中的分类
const selectedCategory = ref('all')
// 票务列表
const tickets = ref([])
// 热门票务
const hotTickets = ref([])
// 秒杀票务
const flashSaleTickets = ref([])
// 加载状态
const loading = ref(false)
// 倒计时
const countdown = ref('02:30:15')

// 加载票务列表
const loadTickets = async () => {
  loading.value = true
  try {
    const params = {
      pageNum: 1,
      pageSize: 20
    }
    
    if (selectedCategory.value !== 'all') {
      params.category = selectedCategory.value
    }
    
    if (searchKeyword.value.trim()) {
      params.keyword = searchKeyword.value.trim()
    }

    const response = await ticketApi.getTicketList(params)
    if (response.code === 200) {
      tickets.value = response.data.list || []
    }
  } catch (error) {
    console.error('加载票务列表失败:', error)
    tickets.value = []
  } finally {
    loading.value = false
  }
}

// 加载热门票务
const loadHotTickets = async () => {
  try {
    const response = await ticketApi.getHotTickets()
    if (response.code === 200) {
      hotTickets.value = response.data || []
    }
  } catch (error) {
    console.error('加载热门票务失败:', error)
  }
}

// 加载秒杀票务
const loadFlashSaleTickets = async () => {
  try {
    const response = await ticketApi.getFlashSaleTickets()
    if (response.code === 200) {
      flashSaleTickets.value = response.data || []
    }
  } catch (error) {
    console.error('加载秒杀票务失败:', error)
  }
}

// 选择分类
const selectCategory = (category) => {
  selectedCategory.value = category
  loadTickets()
}

// 搜索
const handleSearch = () => {
  loadTickets()
}

// 初始化
onMounted(() => {
  loadTickets()
  loadHotTickets()
  loadFlashSaleTickets()
  
  // 简单的倒计时（实际项目中应该从服务器获取）
  setInterval(() => {
    // 这里只是示例，实际应该计算真实倒计时
  }, 1000)
})
</script>

<style scoped>
.home-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 30px 20px;
}

/* 搜索区域 */
.search-container {
  display: flex;
  margin-bottom: 30px;
  max-width: 600px;
}

.search-input {
  flex: 1;
  padding: 12px 15px;
  border: 1px solid #ddd;
  border-radius: 4px 0 0 4px;
  font-size: 16px;
}

.search-input:focus {
  outline: none;
  border-color: #e74c3c;
}

.search-btn {
  padding: 12px 25px;
  background-color: #e74c3c;
  color: white;
  border: none;
  border-radius: 0 4px 4px 0;
  cursor: pointer;
  font-size: 16px;
  transition: background-color 0.3s;
}

.search-btn:hover {
  background-color: #c0392b;
}

/* 分类区域 */
.category-container {
  margin-bottom: 40px;
}

.category-container h2,
.hot-container h2,
.flash-sale-container h2,
.tickets-container h2 {
  margin-bottom: 20px;
  font-weight: 600;
  color: #333;
}

.categories {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
}

.category-item {
  padding: 10px 20px;
  background-color: #fff;
  border-radius: 25px;
  cursor: pointer;
  transition: all 0.3s;
  border: 1px solid #ddd;
}

.category-item:hover,
.category-item.active {
  background-color: #e74c3c;
  color: white;
  border-color: #e74c3c;
}

/* 票务列表 */
.hot-tickets,
.flash-sale-tickets,
.tickets-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 25px;
  margin-bottom: 40px;
}

/* 秒杀倒计时 */
.flash-sale-container .countdown {
  color: #e74c3c;
  font-size: 14px;
  margin-left: 10px;
  font-weight: normal;
}

/* 加载和空状态 */
.loading,
.no-tickets {
  text-align: center;
  padding: 40px;
  color: #666;
  font-size: 16px;
}

/* 响应式 */
@media (max-width: 768px) {
  .search-container {
    flex-direction: column;
  }

  .search-input {
    border-radius: 4px;
    margin-bottom: 10px;
  }

  .search-btn {
    border-radius: 4px;
  }

  .hot-tickets,
  .flash-sale-tickets,
  .tickets-list {
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
    gap: 15px;
  }

  .categories {
    justify-content: center;
  }
}
</style>
