<template>
  <div class="container detail" v-if="strategy">
    <router-link to="/strategy" class="muted back">← 返回攻略列表</router-link>
    <div class="card detail-card">
      <CoverImage :src="strategy.cover" :title="strategy.title" variant="strategy" emoji="🗺️" />
      <div class="detail-body">
        <h2>{{ strategy.title }}</h2>
        <div class="meta">
          <span class="muted">作者：{{ strategy.author }}</span>
          <span class="muted">阅读 {{ strategy.views }}</span>
        </div>
        <p class="content">{{ strategy.content }}</p>
      </div>
    </div>

    <CommentSection target-type="STRATEGY" :target-id="strategy.id" />
  </div>
  <p class="muted empty" v-else>攻略不存在</p>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getStrategyDetail } from '@/api'
import CommentSection from '@/components/CommentSection.vue'
import CoverImage from '@/components/CoverImage.vue'

const route = useRoute()
const strategy = ref(null)

onMounted(async () => {
  try {
    strategy.value = await getStrategyDetail(route.params.id)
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

.cover {
  height: 200px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 24px;
  font-weight: 700;
  text-align: center;
  padding: 0 20px;
  background: linear-gradient(135deg, #27ae60, #82e0aa);
}

.detail-body {
  padding: 24px;
}

.meta {
  display: flex;
  gap: 16px;
  margin: 10px 0 16px;
}

.content {
  font-size: 15px;
  line-height: 1.9;
}

.empty {
  text-align: center;
  padding: 60px 0;
}
</style>
