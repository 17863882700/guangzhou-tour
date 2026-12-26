<template>
  <div class="login-page">
    <div class="card login-box">
      <h2>账号登录</h2>
      <p class="muted">广州旅游文化网</p>
      <form @submit.prevent="onLogin">
        <label>用户名</label>
        <input v-model="username" placeholder="请输入用户名" />
        <label>密码</label>
        <input v-model="password" type="password" placeholder="请输入密码" />
        <button type="submit" class="btn btn-primary login-btn">登 录</button>
      </form>
      <div class="links">
        <router-link to="/register">注册新账号</router-link>
      </div>
      <p class="muted tip">管理员演示账号：admin / 123456</p>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { login } from '@/api'
import { setLogin } from '@/store/auth'
import { toast } from '@/store/toast'

const router = useRouter()
const route = useRoute()
const username = ref('')
const password = ref('')

async function onLogin() {
  if (!username.value || !password.value) {
    toast('请输入用户名和密码', 'warning')
    return
  }
  try {
    const data = await login({ username: username.value, password: password.value })
    setLogin(data)
    if (data.role === 'ADMIN') {
      router.push(route.query.redirect || '/admin')
    } else {
      router.push('/')
    }
  } catch (e) {
    toast(e.message, 'error')
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #c0392b, #96281b);
}

.login-box {
  width: 380px;
  padding: 32px;
}

.login-box h2 {
  margin-bottom: 6px;
}

form {
  margin-top: 20px;
}

label {
  display: block;
  font-size: 14px;
  margin: 12px 0 6px;
}

input {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid var(--border);
  border-radius: 6px;
  font-size: 14px;
}

.login-btn {
  width: 100%;
  margin-top: 22px;
  padding: 11px;
  font-size: 15px;
}

.links {
  margin-top: 14px;
  text-align: center;
}

.links a {
  color: var(--primary);
  font-size: 14px;
}

.tip {
  margin-top: 16px;
  text-align: center;
}
</style>
