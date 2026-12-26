import { reactive, computed } from 'vue'

// 轻量登录状态（localStorage 持久化）
const auth = reactive({
  token: localStorage.getItem('gz_token') || '',
  userId: localStorage.getItem('gz_userId') || null,
  username: localStorage.getItem('gz_username') || '',
  nickname: localStorage.getItem('gz_nickname') || '',
  avatar: localStorage.getItem('gz_avatar') || '',
  role: localStorage.getItem('gz_role') || ''
})

export function setLogin(data) {
  auth.token = data.token
  auth.userId = data.userId
  auth.username = data.username
  auth.nickname = data.nickname
  auth.avatar = data.avatar || ''
  auth.role = data.role
  localStorage.setItem('gz_token', data.token)
  localStorage.setItem('gz_userId', data.userId)
  localStorage.setItem('gz_username', data.username)
  localStorage.setItem('gz_nickname', data.nickname)
  localStorage.setItem('gz_avatar', data.avatar || '')
  localStorage.setItem('gz_role', data.role)
}

export function logout() {
  auth.token = ''
  auth.userId = null
  auth.username = ''
  auth.nickname = ''
  auth.avatar = ''
  auth.role = ''
  localStorage.removeItem('gz_token')
  localStorage.removeItem('gz_userId')
  localStorage.removeItem('gz_username')
  localStorage.removeItem('gz_nickname')
  localStorage.removeItem('gz_avatar')
  localStorage.removeItem('gz_role')
}

export const isAdmin = computed(() => auth.role === 'ADMIN')

export default auth
