<template>
  <div class="container detail" v-if="food">
    <router-link to="/food" class="muted back">← 返回美食列表</router-link>
    <div class="card detail-card">
      <ImageGallery :images="food.images || food.image" :title="food.name" variant="food" emoji="🍤" />
      <div class="detail-body">
        <h2>{{ food.name }}</h2>
        <div class="meta">
          <span class="tag">{{ food.category }}</span>
        </div>
        <p class="intro">{{ food.story }}</p>
      </div>
    </div>

    <CommentSection target-type="FOOD" :target-id="food.id" />
  </div>
  <p class="muted empty" v-else>美食不存在</p>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getFoodDetail } from '@/api'
import CommentSection from '@/components/CommentSection.vue'
import ImageGallery from '@/components/ImageGallery.vue'

const route = useRoute()
const food = ref(null)

onMounted(async () => {
  try {
    food.value = await getFoodDetail(route.params.id)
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

.detail-body {
  padding: 24px;
}

.meta {
  display: flex;
  gap: 16px;
  align-items: center;
  margin: 12px 0;
}

.intro {
  margin: 12px 0;
  font-size: 15px;
  line-height: 1.9;
}

.empty {
  text-align: center;
  padding: 60px 0;
}
</style>
