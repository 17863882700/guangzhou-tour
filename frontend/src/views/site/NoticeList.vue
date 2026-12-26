<template>
  <div class="container section">
    <h3 class="section-title">活动公告</h3>
    <div class="notice-list" v-if="list.length">
      <div class="card notice-item" v-for="n in list" :key="n.id">
        <div class="notice-title">{{ n.title }}</div>
        <p class="intro">{{ n.content }}</p>
        <div class="muted">发布时间：{{ formatTime(n.publishTime) }}</div>
      </div>
    </div>
    <p class="muted empty" v-else>暂无公告</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getNotices } from '@/api'

const list = ref([])

function formatTime(t) {
  return t ? t.replace('T', ' ').slice(0, 16) : ''
}

onMounted(async () => {
  try {
    list.value = await getNotices() || []
  } catch (e) {
    console.error(e)
  }
})
</script>

<style scoped>
.section {
  margin-top: 30px;
}

.notice-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.notice-item {
  padding: 20px;
}

.notice-title {
  font-weight: 600;
  font-size: 17px;
  margin-bottom: 8px;
}

.intro {
  margin-bottom: 10px;
  font-size: 14px;
}

.empty {
  padding: 40px 0;
  text-align: center;
}
</style>
