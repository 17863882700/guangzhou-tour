<template>
  <div>
    <div class="toolbar">
      <h3 class="section-title" style="margin:0">评论审核</h3>
      <div class="filter">
        <select v-model="status" @change="changeFilter">
          <option :value="null">全部状态</option>
          <option :value="0">待审核</option>
          <option :value="1">已通过</option>
          <option :value="-1">已驳回</option>
        </select>
      </div>
    </div>

    <div class="card table-wrap">
      <table>
        <thead>
          <tr><th>ID</th><th>昵称</th><th>对象</th><th>内容</th><th>评分</th><th>状态</th><th>置顶</th><th>时间</th><th>操作</th></tr>
        </thead>
        <tbody>
          <tr v-for="item in list" :key="item.id">
            <td>{{ item.id }}</td>
            <td>
              <div class="admin-user">
                <img v-if="avatarUrl(item)" class="avatar" :src="avatarUrl(item)" :alt="item.nickname" />
                <span v-else class="avatar avatar--fallback">{{ firstChar(item) }}</span>
                <span>{{ item.nickname || '匿名游客' }}</span>
              </div>
            </td>
            <td>{{ item.targetType }} #{{ item.targetId }}</td>
            <td class="intro">{{ item.content }}</td>
            <td>★ {{ item.score }}</td>
            <td>
              <span class="tag" :class="statusClass(item.status)">{{ statusText(item.status) }}</span>
            </td>
            <td>{{ item.isTop === 1 ? '是' : '否' }}</td>
            <td class="muted">{{ formatTime(item.createTime) }}</td>
            <td class="ops">
              <button class="btn btn-primary btn-sm" @click="review(item, 1)" v-if="item.status !== 1">通过</button>
              <button class="btn btn-outline btn-sm" @click="review(item, -1)" v-if="item.status !== -1">驳回</button>
              <button class="btn btn-outline btn-sm" @click="toggleTop(item)">
                {{ item.isTop === 1 ? '取消置顶' : '置顶' }}
              </button>
              <button class="btn btn-danger btn-sm" @click="onDelete(item)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="pager" v-if="total > SIZE">
      <button class="btn btn-outline btn-sm" :disabled="page === 1" @click="prevPage">上一页</button>
      <span class="muted">第 {{ page }} 页 · 共 {{ total }} 条</span>
      <button class="btn btn-outline btn-sm" :disabled="page * SIZE >= total" @click="nextPage">下一页</button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminCommentList, adminCommentReview, adminCommentTop, adminCommentDelete } from '@/api'
import { toast } from '@/store/toast'

const list = ref([])
const status = ref(null)
const page = ref(1)
const total = ref(0)
const SIZE = 10

async function load() {
  const params = { page: page.value, size: SIZE }
  if (status.value !== null) params.status = status.value
  const res = await adminCommentList(params)
  list.value = res.records || []
  total.value = res.total || 0
}

function changeFilter() {
  page.value = 1
  load()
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

function statusText(s) {
  return s === 1 ? '已通过' : s === 0 ? '待审核' : '已驳回'
}

function statusClass(s) {
  return s === 1 ? 'on' : s === 0 ? 'wait' : 'off'
}

function formatTime(t) {
  return t ? t.replace('T', ' ').slice(0, 16) : ''
}

function avatarUrl(item) {
  const raw = (item.avatar || '').trim()
  if (!raw) return ''
  if (raw.includes('example.com')) return ''
  return raw
}

function firstChar(item) {
  return (item.nickname || '匿名游客').slice(0, 1)
}

async function review(item, s) {
  try {
    await adminCommentReview(item.id, s)
    load()
    toast('审核操作成功')
  } catch (e) {
    toast(e.message, 'error')
  }
}

async function toggleTop(item) {
  try {
    await adminCommentTop(item.id, item.isTop === 1 ? 0 : 1)
    load()
    toast('置顶状态已更新')
  } catch (e) {
    toast(e.message, 'error')
  }
}

async function onDelete(item) {
  if (!confirm('确定删除该评论？')) return
  try {
    await adminCommentDelete(item.id)
    load()
    toast('删除成功')
  } catch (e) {
    toast(e.message, 'error')
  }
}

onMounted(load)
</script>

<style scoped>
.toolbar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.filter select { padding: 8px 12px; border: 1px solid var(--border); border-radius: 6px; background: #fff; }
.table-wrap { overflow-x: auto; }
table { width: 100%; border-collapse: collapse; font-size: 14px; }
th, td { padding: 12px 14px; border-bottom: 1px solid var(--border); text-align: left; }
th { background: #faf7f2; }
.intro { max-width: 300px; }
.ops { display: flex; gap: 8px; flex-wrap: wrap; }
.admin-user { display: flex; align-items: center; gap: 8px; }
.avatar {
  width: 28px;
  height: 28px;
  border-radius: 50%;
  object-fit: cover;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 12px;
  font-weight: 600;
}
.avatar--fallback { background: linear-gradient(135deg, #2980b9, #6dd5fa); }
.pager { display: flex; align-items: center; gap: 12px; margin-top: 16px; justify-content: center; }
.pager button:disabled { opacity: 0.45; cursor: not-allowed; }
.tag.off { background: #eee; color: var(--text-light); }
.tag.wait { background: #fef5e7; color: #e67e22; }
</style>
