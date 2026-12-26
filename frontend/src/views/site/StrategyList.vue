<template>
  <div class="container section">
    <h3 class="section-title">游玩攻略</h3>
    <div class="grid grid-2">
      <router-link to="/strategy/{{ st.id }}" class="card item" v-for="st in list" :key="st.id">
        <CoverImage :src="st.cover" :title="st.title" variant="strategy" emoji="🗺️" />
        <div class="item-body">
          <div class="item-title">{{ st.title }}</div>
          <p class="intro">{{ st.content }}</p>
          <div class="muted">{{ st.author }} · 阅读 {{ st.views }}</div>
        </div>
      </router-link>
    </div>
    <p class="muted empty" v-if="!list.length">暂无攻略</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getStrategyList } from '@/api'
import CoverImage from '@/components/CoverImage.vue'

const list = ref([])

onMounted(async () => {
  try {
    list.value = await getStrategyList() || []
  } catch (e) {
    console.error(e)
  }
})
</script>

<style scoped>
.section {
  margin-top: 30px;
}

.grid {
  display: grid;
  gap: 20px;
  grid-template-columns: repeat(2, 1fr);
}

.cover {
  height: 150px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-weight: 600;
  text-align: center;
  padding: 0 16px;
  background: linear-gradient(135deg, #27ae60, #82e0aa);
}

.item-body {
  padding: 16px;
}

.item-title {
  font-weight: 600;
  margin-bottom: 8px;
}

.intro {
  font-size: 14px;
  color: var(--text-light);
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  margin-bottom: 8px;
}

.empty {
  padding: 40px 0;
  text-align: center;
}

@media (max-width: 800px) {
  .grid {
    grid-template-columns: 1fr;
  }
}
</style>
