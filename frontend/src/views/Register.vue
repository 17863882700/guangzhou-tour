<template>
  <div class="login-page">
    <div class="card login-box">
      <h2>注册新账号</h2>
      <p class="muted">注册后可发表评论</p>
      <form @submit.prevent="onRegister">
        <label>用户名</label>
        <input v-model="username" placeholder="3-50 个字符" />
        <label>昵称（可选）</label>
        <input v-model="nickname" placeholder="默认使用用户名" />
        <label>密码</label>
        <input v-model="password" type="password" placeholder="至少 6 位" />
        <label>确认密码</label>
        <input v-model="confirm" type="password" placeholder="再次输入密码" />
        <button type="submit" class="btn btn-primary login-btn">注 册</button>
      </form>
      <div class="links">
        已有账号？<router-link to="/login">去登录</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { register } from '@/api'
import { setLogin } from '@/store/auth'
import { toast } from '@/store/toast'

const router = useRouter()
const username = ref('')
const nickname = ref('')
const password = ref('')
const confirm = ref('')

async function onRegister() {
  if (!username.value.trim() || !password.value) {
    toast('请填写用户名和密码', 'warning')
    return
  }
  if (password.value.length < 6) {
    toast('密码长度至少 6 位', 'warning')
    return
  }
  if (password.value !== confirm.value) {
    toast('两次输入的密码不一致', 'warning')
    return
  }
  try {
    const data = await register({
      username: username.value.trim(),
      nickname: nickname.value.trim(),
      password: password.value
    })
    setLogin(data)
    toast('注册成功，已自动登录')
    router.push('/')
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
  background: linear-gradient(135deg, #27ae60, #1e8449);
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
  font-size: 14px;
}

.links a {
  color: var(--primary);
}
</style>
