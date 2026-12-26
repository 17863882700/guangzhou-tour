<template>
  <div class="container section">
    <h3 class="section-title">岭南美食</h3>

    <div class="filter-bar">
      <button class="btn btn-sm" :class="category === '' ? 'btn-primary' : 'btn-outline'" @click="setCategory('')">全部</button>
      <button
        v-for="c in categories"
        :key="c"
        class="btn btn-sm"
        :class="category === c ? 'btn-primary' : 'btn-outline'"
        @click="setCategory(c)"
      >{{ c }}</button>
    </div>

    <div class="grid grid-4" v-if="list.length">
      <router-link to="/food/{{ f.id }}" class="card item" v-for="f in list" :key="f.id">
        <CoverImage :src="f.image || f.images" :title="f.name" variant="food" emoji="🍤" />
        <div class="item-body">
          <div class="item-title">{{ f.name }}</div>
          <span class="tag">{{ f.category }}</span>
          <p class="intro">{{ f.story }}</p>
        </div>
      </router-link>
    </div>
    <p class="muted empty" v-else>暂无相关美食</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getFoodList } from '@/api'
import CoverImage from '@/components/CoverImage.vue'

const list = ref([])
const category = ref('')
const categories = ['早茶', '糖水', '粤式菜品']

async function load() {
  try {
    list.value = await getFoodList({ category: category.value }) || []
  } catch (e) {
    console.error(e)
  }
}

function setCategory(c) {
  category.value = c
  load()
}

onMounted(load)
</script>

<style scoped>
.section {
  margin-top: 30px;
}

.filter-bar {
  display: flex;
  gap: 10px;
  margin-bottom: 24px;
  flex-wrap: wrap;
}

.grid {
  display: grid;
  gap: 20px;
  grid-template-columns: repeat(4, 1fr);
}

.cover {
  height: 140px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-weight: 600;
  background: linear-gradient(135deg, #e67e22, #f5b041);
}

.item-body {
  padding: 14px;
}

.item-title {
  font-weight: 600;
  margin-bottom: 6px;
}

.intro {
  margin-top: 8px;
  font-size: 13px;
  color: var(--text-light);
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.empty {
  padding: 40px 0;
  text-align: center;
}

@media (max-width: 900px) {
  .grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
