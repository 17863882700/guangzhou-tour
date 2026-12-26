<template>
  <div class="admin-layout">
    <aside class="sidebar">
      <div class="side-title">广州旅游后台</div>
      <nav class="side-nav">
        <router-link to="/admin" exact-active-class="active">概览</router-link>
        <router-link to="/admin/scenic" active-class="active">景点管理</router-link>
        <router-link to="/admin/food" active-class="active">美食管理</router-link>
        <router-link to="/admin/heritage" active-class="active">非遗管理</router-link>
        <router-link to="/admin/strategy" active-class="active">攻略管理</router-link>
        <router-link to="/admin/banner" active-class="active">轮播管理</router-link>
        <router-link to="/admin/notice" active-class="active">公告管理</router-link>
        <router-link to="/admin/comment" active-class="active">评论审核</router-link>
      </nav>
    </aside>

    <div class="admin-main">
      <header class="admin-top">
        <span class="muted">欢迎，{{ auth.nickname || auth.username }}</span>
        <div>
          <router-link to="/" class="btn btn-outline btn-sm">查看前台</router-link>
          <button class="btn btn-danger btn-sm" @click="onLogout">退出登录</button>
        </div>
      </header>
      <section class="admin-content">
        <router-view />
      </section>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import auth, { logout } from '@/store/auth'

const router = useRouter()

function onLogout() {
  logout()
  router.push('/login')
}
</script>

<style scoped>
.admin-layout {
  display: flex;
  min-height: 100vh;
}

.sidebar {
  width: 220px;
  background: #2c3e50;
  color: #ecf0f1;
  padding: 20px 0;
  flex-shrink: 0;
}

.side-title {
  font-size: 18px;
  font-weight: 700;
  padding: 0 20px 20px;
  border-bottom: 1px solid #3d566e;
}

.side-nav {
  display: flex;
  flex-direction: column;
  margin-top: 10px;
}

.side-nav a {
  padding: 12px 20px;
  font-size: 15px;
  color: #bdc3c7;
}

.side-nav a.active,
.side-nav a:hover {
  background: #34495e;
  color: #fff;
}

.admin-main {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.admin-top {
  height: 56px;
  background: #fff;
  box-shadow: var(--shadow);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
}

.admin-content {
  padding: 24px;
}
</style>
