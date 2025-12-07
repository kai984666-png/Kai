<template>
  <nav class="navbar">
    <div class="nav-container">
      <div class="nav-logo">
        <h2>票务购票</h2>
      </div>
      <ul class="nav-menu">
        <li class="nav-item">
          <router-link to="/" class="nav-link">首页</router-link>
        </li>
        <li class="nav-item">
          <router-link to="/wishlist" class="nav-link">想看</router-link>
        </li>
        <li class="nav-item">
          <router-link to="/orders" class="nav-link">票夹</router-link>
        </li>
        <li class="nav-item">
          <router-link v-if="!isLoggedIn" to="/profile" class="nav-link">我的</router-link>
          <router-link v-else to="/profile" class="nav-link">我的</router-link>
        </li>
      </ul>
    </div>
  </nav>
</template>

<script setup>
import { computed } from 'vue'
import { useUserStore } from '../stores/user'

const userStore = useUserStore()
const isLoggedIn = computed(() => userStore.isLoggedIn())
</script>

<style scoped>
.navbar {
  background-color: #fff;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 100;
}

.nav-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 70px;
}

.nav-logo h2 {
  color: #e74c3c;
  font-weight: 700;
}

.nav-menu {
  display: flex;
  list-style: none;
  gap: 30px;
}

.nav-item {
  margin: 0;
}

.nav-link {
  text-decoration: none;
  color: #333;
  font-weight: 500;
  padding: 10px 0;
  position: relative;
  transition: color 0.3s;
}

.nav-link:hover,
.nav-link.router-link-active {
  color: #e74c3c;
}

.nav-link.router-link-active::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 3px;
  background-color: #e74c3c;
}

@media (max-width: 768px) {
  .nav-menu {
    gap: 15px;
  }
}
</style>



