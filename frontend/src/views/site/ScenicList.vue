<template>
  <div class="container section">
    <h3 class="section-title">景点列表</h3>

    <div class="filter-bar">
      <select v-model="district" @change="search">
        <option value="">全部行政区</option>
        <option v-for="d in districts" :key="d" :value="d">{{ d }}</option>
      </select>
      <input v-model="keyword" placeholder="搜索景点名称 / 介绍" @keyup.enter="search" />
      <button class="btn btn-primary" @click="search">搜索</button>
    </div>

    <div class="grid grid-4" v-if="list.length">
      <router-link to="/scenic/{{ s.id }}" class="card item" v-for="s in list" :key="s.id">
        <CoverImage :src="s.images" :title="s.name" variant="scenic" emoji="🏞️" />
        <div class="item-body">
          <div class="item-title">{{ s.name }}</div>
          <div class="muted">{{ s.district }} · 热度 {{ s.views }}</div>
          <p class="intro">{{ s.intro }}</p>
        </div>
      </router-link>
    </div>
    <p class="muted empty" v-else>暂无相关景点</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getScenicList } from '@/api'
import CoverImage from '@/components/CoverImage.vue'

const list = ref([])
const district = ref('')
const keyword = ref('')
const districts = ['越秀', '荔湾', '天河', '海珠', '番禺']

async function load() {
  try {
    list.value = await getScenicList({ district: district.value, keyword: keyword.value }) || []
  } catch (e) {
    console.error(e)
  }
}

function search() {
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
  gap: 12px;
  margin-bottom: 24px;
  flex-wrap: wrap;
}

.filter-bar select,
.filter-bar input {
  padding: 8px 12px;
  border: 1px solid var(--border);
  border-radius: 6px;
  font-size: 14px;
  background: #fff;
}

.filter-bar input {
  width: 240px;
}

.grid {
  display: grid;
  gap: 20px;
  grid-template-columns: repeat(4, 1fr);
}

.item:hover {
  transform: translateY(-4px);
}

.cover {
  height: 140px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-weight: 600;
  background: linear-gradient(135deg, #2980b9, #6dd5fa);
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
  -webkit-line-clamp: 2;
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
