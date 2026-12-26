<template>
  <div class="comment-section">
    <h4 class="comment-title">网友评论（{{ comments.length }}）</h4>

    <!-- 未登录：引导登录 -->
    <div class="card comment-form" v-if="!auth.token">
      <p class="muted">登录后即可发表评论，
        <router-link to="/login" class="link">去登录</router-link>
        或 <router-link to="/register" class="link">注册新账号</router-link>
      </p>
    </div>

    <!-- 已登录：评论表单 -->
    <div class="comment-form card" v-else>
      <textarea v-model="content" rows="3" placeholder="写下你的看法，提交后需审核通过显示"></textarea>
      <div class="form-row">
        <select v-model="score">
          <option :value="5">5 分</option>
          <option :value="4">4 分</option>
          <option :value="3">3 分</option>
          <option :value="2">2 分</option>
          <option :value="1">1 分</option>
        </select>
        <button class="btn btn-primary" @click="onSubmit">提交评论</button>
      </div>
    </div>

    <div class="comment-list">
      <div class="comment-item card" v-for="c in comments" :key="c.id">
        <div class="comment-head">
          <div class="comment-user">
            <img
              v-if="avatarUrl(c) && !avatarErrors.has(c.id)"
              class="avatar"
              :src="avatarUrl(c)"
              :alt="displayName(c)"
              @error="onAvatarError(c)"
            />
            <span v-else class="avatar avatar--fallback">{{ firstChar(c) }}</span>
            <span class="username">{{ displayName(c) }}</span>
          </div>
          <span class="score">★ {{ c.score }} 分</span>
          <span class="tag" v-if="c.isTop === 1">置顶</span>
        </div>
        <p>{{ c.content }}</p>
        <div class="muted">{{ formatTime(c.createTime) }}</div>
      </div>
      <p class="muted empty" v-if="!comments.length">暂无评论，来抢沙发～</p>
    </div>
    <div class="pager" v-if="total > SIZE">
      <button class="btn btn-outline btn-sm" :disabled="page === 1" @click="prevPage">上一页</button>
      <span class="muted">第 {{ page }} 页 · 共 {{ total }} 条</span>
      <button class="btn btn-outline btn-sm" :disabled="page * SIZE >= total" @click="nextPage">下一页</button>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { getCommentList, submitComment } from '@/api'
import auth from '@/store/auth'
import { toast } from '@/store/toast'

const props = defineProps({
  targetType: { type: String, required: true },
  targetId: { type: [Number, String], required: true }
})

const comments = ref([])
const content = ref('')
const score = ref(5)
const page = ref(1)
const total = ref(0)
const SIZE = 5
// 头像加载失败的评论 id 集合，回退到首字符圆形头像
const avatarErrors = reactive(new Set())

async function load() {
  try {
    const res = await getCommentList({
      targetType: props.targetType,
      targetId: props.targetId,
      page: page.value,
      size: SIZE
    })
    comments.value = res.records || []
    total.value = res.total || 0
  } catch (e) {
    console.error(e)
  }
}

function prevPage() {
  if (page.value > 1) {
    page.value--
    load()
  }
}

function nextPage() {
  if (page.value * SIZE < total.value) {
    page.value++
    load()
  }
}

async function onSubmit() {
  if (!auth.token) {
    toast('请先登录后再评论', 'warning')
    return
  }
  if (!content.value.trim()) {
    toast('评论内容不能为空', 'warning')
    return
  }
  try {
    await submitComment({
      targetType: props.targetType,
      targetId: props.targetId,
      content: content.value,
      score: score.value,
      userId: auth.userId
    })
    toast('提交成功，等待审核通过后显示')
    content.value = ''
    load()
  } catch (e) {
    toast(e.message, 'error')
  }
}

function formatTime(t) {
  return t ? t.replace('T', ' ').slice(0, 16) : ''
}

function displayName(c) {
  return c.nickname && c.nickname.trim() ? c.nickname : '匿名游客'
}

function avatarUrl(c) {
  const raw = (c.avatar || '').trim()
  if (!raw) return ''
  if (raw.includes('example.com')) return ''
  return raw
}

function firstChar(c) {
  return displayName(c).slice(0, 1)
}

function onAvatarError(c) {
  avatarErrors.add(c.id)
}

onMounted(load)
</script>

<style scoped>
.comment-section {
  margin-top: 30px;
}

.comment-title {
  margin-bottom: 16px;
}

.comment-form {
  padding: 16px;
  margin-bottom: 20px;
}

.comment-form textarea {
  width: 100%;
  border: 1px solid var(--border);
  border-radius: 6px;
  padding: 10px;
  resize: vertical;
  font-family: inherit;
}

.link {
  color: var(--primary);
}

.form-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 10px;
}

.form-row select {
  padding: 6px 10px;
  border: 1px solid var(--border);
  border-radius: 6px;
}

.comment-item {
  padding: 14px 16px;
  margin-bottom: 12px;
}

.comment-head {
  display: flex;
  gap: 12px;
  align-items: center;
  margin-bottom: 6px;
}

.comment-user {
  display: flex;
  align-items: center;
  gap: 8px;
}

.avatar {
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

.avatar--fallback {
  background: linear-gradient(135deg, #2980b9, #6dd5fa);
}

.pager {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-top: 16px;
  justify-content: center;
}

.pager button:disabled {
  opacity: 0.45;
  cursor: not-allowed;
}

.username {
  font-weight: 600;
  color: var(--text);
}

.score {
  color: var(--accent);
  font-size: 13px;
}

.empty {
  padding: 20px 0;
}
</style>
