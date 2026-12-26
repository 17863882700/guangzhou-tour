<template>
  <div class="site">
    <header class="site-header">
      <div class="container header-inner">
        <router-link to="/" class="logo">
          <span class="logo-icon">粤</span>
          <span class="logo-text">广州旅游文化网</span>
        </router-link>
        <nav class="nav">
          <router-link to="/" active-class="active" exact-active-class="active">首页</router-link>
          <router-link to="/scenic" active-class="active">景点</router-link>
          <router-link to="/food" active-class="active">美食</router-link>
          <router-link to="/heritage" active-class="active">非遗</router-link>
          <router-link to="/strategy" active-class="active">攻略</router-link>
          <router-link to="/notice" active-class="active">公告</router-link>
        </nav>
        <div class="header-right">
          <template v-if="auth.token">
            <router-link to="/profile" class="user-link">
              <img v-if="avatarUsable" :src="auth.avatar" alt="头像" class="head-avatar" />
              <span v-else class="head-avatar head-avatar--fallback">{{ headChar }}</span>
              <span class="hello">你好，{{ auth.nickname || auth.username }}</span>
            </router-link>
            <router-link v-if="auth.role === 'ADMIN'" to="/admin" class="btn btn-outline btn-sm">后台管理</router-link>
            <button class="btn btn-outline btn-sm" @click="onLogout">退出</button>
          </template>
          <template v-else>
            <router-link to="/login" class="btn btn-outline btn-sm">登录</router-link>
            <router-link to="/register" class="btn btn-primary btn-sm">注册</router-link>
          </template>
        </div>
      </div>
    </header>

    <main class="site-main">
      <router-view />
    </main>

    <footer class="site-footer">
      <div class="container">
        <p>广州旅游文化网 · 基于 SpringBoot + Vue3 实训项目</p>
        <p class="muted">岭南风物 · 羊城印象</p>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import auth, { logout } from '@/store/auth'

const router = useRouter()

const avatarUsable = computed(() => {
  const raw = (auth.avatar || '').trim()
  return !!raw && !raw.includes('example.com')
})

const headChar = computed(() => (auth.nickname || auth.username || '游').slice(0, 1))

function onLogout() {
  logout()
  router.push('/')
}
</script>

<style scoped>
.site {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.site-main {
  flex: 1;
}

.site-header {
  background: #fff;
  box-shadow: var(--shadow);
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 64px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 10px;
  font-weight: 700;
  font-size: 18px;
}

.logo-icon {
  width: 36px;
  height: 36px;
  border-radius: 8px;
  background: var(--primary);
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
}

.nav {
  display: flex;
  gap: 24px;
}

.nav a {
  font-size: 15px;
  color: var(--text);
  padding: 6px 2px;
}

.nav a.active,
.nav a:hover {
  color: var(--primary);
  border-bottom: 2px solid var(--primary);
}

.header-right {
  display: flex;
  align-items: center;
  gap: 10px;
}

.hello {
  font-size: 14px;
  color: var(--text-light);
}

.user-link {
  display: flex;
  align-items: center;
  gap: 8px;
}

.head-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  object-fit: cover;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 14px;
  font-weight: 600;
}

.head-avatar--fallback {
  background: linear-gradient(135deg, #2980b9, #6dd5fa);
}

.site-footer {
  background: #2c3e50;
  color: #ecf0f1;
  text-align: center;
  padding: 24px 0;
  margin-top: 40px;
}

.site-footer p {
  margin-bottom: 6px;
}

@media (max-width: 768px) {
  .header-inner {
    flex-wrap: wrap;
    height: auto;
    padding: 10px 0;
    gap: 10px;
  }

  .nav {
    flex-wrap: wrap;
    gap: 14px;
    order: 3;
    width: 100%;
  }

  .header-right {
    width: 100%;
    justify-content: flex-end;
  }
}
</style>
