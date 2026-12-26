<template>
  <div class="container detail" v-if="scenic">
    <router-link to="/scenic" class="muted back">← 返回景点列表</router-link>
    <div class="card detail-card">
      <ImageGallery :images="scenic.images" :title="scenic.name" variant="scenic" emoji="🏞️" />
      <div class="detail-body">
        <h2>{{ scenic.name }}</h2>
        <div class="meta">
          <span class="tag">{{ scenic.district }}</span>
          <span class="muted">开放时间：{{ scenic.openTime }}</span>
          <span class="muted">门票：{{ scenic.ticketPrice }} 元</span>
          <span class="muted">热度 {{ scenic.views }}</span>
        </div>
        <p class="intro">{{ scenic.intro }}</p>
        <p class="muted">亮点：{{ scenic.highlight }}</p>
      </div>
    </div>

    <CommentSection target-type="SCENIC" :target-id="scenic.id" />
  </div>
  <p class="muted empty" v-else>景点不存在</p>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getScenicDetail } from '@/api'
import CommentSection from '@/components/CommentSection.vue'
import ImageGallery from '@/components/ImageGallery.vue'

const route = useRoute()
const scenic = ref(null)

onMounted(async () => {
  try {
    scenic.value = await getScenicDetail(route.params.id)
  } catch (e) {
    console.error(e)
  }
})
</script>

<style scoped>
.detail {
  margin-top: 30px;
}

.back {
  display: inline-block;
  margin-bottom: 16px;
}

.detail-card {
  display: flex;
  flex-direction: column;
}

.cover {
  height: 220px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 26px;
  font-weight: 700;
  background: linear-gradient(135deg, #2980b9, #6dd5fa);
}

.detail-body {
  padding: 24px;
}

.meta {
  display: flex;
  gap: 16px;
  align-items: center;
  margin: 12px 0;
  flex-wrap: wrap;
}

.intro {
  margin: 12px 0;
  font-size: 15px;
}

.empty {
  text-align: center;
  padding: 60px 0;
}
</style>
