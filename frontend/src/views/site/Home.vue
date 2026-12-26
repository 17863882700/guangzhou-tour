<template>
  <div class="home">
    <!-- 轮播 -->
    <section class="banner-wrap" v-if="banners.length">
      <div class="banner-slide" :style="bannerStyle">
        <div class="banner-mask">
          <h2>{{ currentBanner.title }}</h2>
        </div>
      </div>
      <div class="banner-dots">
        <span
          v-for="(b, i) in banners"
          :key="b.id"
          :class="{ active: i === idx }"
          @click="idx = i"
        ></span>
      </div>
    </section>

    <!-- 公告 -->
    <section class="container section">
      <div class="card notice-bar">
        <span class="tag">公告</span>
        <router-link v-for="n in notices" :key="n.id" to="/notice" class="notice-item">
          {{ n.title }}
        </router-link>
      </div>
    </section>

    <!-- 文化板块快捷入口 -->
    <section class="container section">
      <div class="quick-grid">
        <router-link to="/scenic" class="quick-card">
          <span class="quick-icon">🏞️</span>
          <span class="quick-title">广州景点</span>
          <span class="muted">山水名城 · 名胜古迹</span>
        </router-link>
        <router-link to="/food" class="quick-card">
          <span class="quick-icon">🍤</span>
          <span class="quick-title">岭南美食</span>
          <span class="muted">早茶糖水 · 粤式风味</span>
        </router-link>
        <router-link to="/heritage" class="quick-card">
          <span class="quick-icon">🎭</span>
          <span class="quick-title">非遗文化</span>
          <span class="muted">广绣广彩 · 醒狮粤剧</span>
        </router-link>
        <router-link to="/strategy" class="quick-card">
          <span class="quick-icon">🗺️</span>
          <span class="quick-title">游玩攻略</span>
          <span class="muted">精选线路 · 游玩指南</span>
        </router-link>
      </div>
    </section>

    <!-- 数据统计 -->
    <section class="container section">
      <div class="card stat-strip">
        <div class="stat-item" v-for="st in stats" :key="st.label">
          <div class="stat-num">{{ st.value }}</div>
          <div class="muted">{{ st.label }}</div>
        </div>
      </div>
    </section>

    <!-- 景点 -->
    <section class="container section">
      <h3 class="section-title">热门景点</h3>
      <div class="grid grid-4">
        <router-link to="/scenic/{{ s.id }}" class="card item" v-for="s in scenicTop" :key="s.id">
          <CoverImage :src="s.images" :title="s.name" variant="scenic" emoji="🏞️" />
          <div class="item-body">
            <div class="item-title">{{ s.name }}</div>
            <div class="muted">{{ s.district }} · 热度 {{ s.views }}</div>
          </div>
        </router-link>
      </div>
    </section>

    <!-- 美食 -->
    <section class="container section">
      <h3 class="section-title">岭南美食</h3>
      <div class="grid grid-4">
        <router-link to="/food" class="card item" v-for="f in foodTop" :key="f.id">
          <CoverImage :src="f.image || f.images" :title="f.name" variant="food" emoji="🍤" />
          <div class="item-body">
            <div class="item-title">{{ f.name }}</div>
            <span class="tag">{{ f.category }}</span>
          </div>
        </router-link>
      </div>
    </section>

    <!-- 攻略 -->
    <section class="container section">
      <h3 class="section-title">游玩攻略</h3>
      <div class="grid grid-3">
        <router-link to="/strategy/{{ st.id }}" class="card item" v-for="st in strategyTop" :key="st.id">
          <CoverImage :src="st.cover" :title="st.title" variant="strategy" emoji="🗺️" />
          <div class="item-body">
            <div class="item-title">{{ st.title }}</div>
            <div class="muted">{{ st.author }} · 阅读 {{ st.views }}</div>
          </div>
        </router-link>
      </div>
    </section>

    <!-- 景点热度排行 -->
    <section class="container section" v-if="hotRank.length">
      <h3 class="section-title">热门景点访问热度排行</h3>
      <div class="card chart-card">
        <BarChart :items="hotRank" />
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { getBanners, getNotices, getScenicList, getFoodList, getStrategyList } from '@/api'
import CoverImage from '@/components/CoverImage.vue'
import BarChart from '@/components/BarChart.vue'

const banners = ref([])
const notices = ref([])
const scenics = ref([])
const foods = ref([])
const strategies = ref([])
const idx = ref(0)

const currentBanner = computed(() => banners.value[idx.value] || { title: '广州旅游文化网', imageUrl: '' })

const bannerStyle = computed(() => {
  const url = (currentBanner.value.imageUrl || '').trim()
  const usable = !!url && !url.includes('example.com')
  return usable ? { backgroundImage: `url(${url})` } : {}
})

// 景点浏览量 Top 5 热度排行
const hotRank = computed(() =>
  [...(scenics.value || [])]
    .sort((a, b) => (b.views || 0) - (a.views || 0))
    .slice(0, 5)
    .map((s) => ({ name: s.name, value: s.views || 0 }))
)

// 首页展示取前几条
const scenicTop = computed(() => scenics.value.slice(0, 4))
const foodTop = computed(() => foods.value.slice(0, 4))
const strategyTop = computed(() => strategies.value.slice(0, 3))

// 站点数据统计
const stats = computed(() => {
  const views =
    (scenics.value || []).reduce((a, x) => a + (x.views || 0), 0) +
    (strategies.value || []).reduce((a, x) => a + (x.views || 0), 0)
  return [
    { label: '收录景点', value: scenics.value.length },
    { label: '特色美食', value: foods.value.length },
    { label: '精选攻略', value: strategies.value.length },
    { label: '累计浏览', value: views }
  ]
})

onMounted(async () => {
  try {
    const [b, n, s, f, st] = await Promise.all([
      getBanners(), getNotices(), getScenicList(), getFoodList(), getStrategyList()
    ])
    banners.value = b || []
    notices.value = n || []
    scenics.value = s || []
    foods.value = f || []
    strategies.value = st || []
  } catch (e) {
    console.error(e)
  }
})
</script>

<style scoped>
.section {
  margin-top: 36px;
}

.banner-wrap {
  position: relative;
  height: 360px;
  background: linear-gradient(135deg, #c0392b, #e67e22);
}

.banner-slide {
  width: 100%;
  height: 100%;
  background-size: cover;
  background-position: center;
  display: flex;
  align-items: center;
}

.banner-mask {
  width: 100%;
  background: rgba(0, 0, 0, 0.35);
  padding: 30px 0;
  text-align: center;
  color: #fff;
}

.banner-mask h2 {
  font-size: 30px;
}

.banner-dots {
  position: absolute;
  bottom: 16px;
  left: 0;
  right: 0;
  display: flex;
  justify-content: center;
  gap: 8px;
}

.banner-dots span {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.5);
  cursor: pointer;
}

.banner-dots span.active {
  background: #fff;
}

.notice-bar {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 14px 20px;
  flex-wrap: wrap;
}

.notice-item {
  font-size: 14px;
  color: var(--text);
}

.notice-item:hover {
  color: var(--primary);
}

.quick-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.quick-card {
  background: var(--card);
  border-radius: var(--radius);
  box-shadow: var(--shadow);
  padding: 24px 18px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6px;
  transition: transform 0.2s;
}

.quick-card:hover {
  transform: translateY(-4px);
}

.quick-icon {
  font-size: 30px;
}

.quick-title {
  font-weight: 600;
  font-size: 16px;
}

.grid {
  display: grid;
  gap: 20px;
}

.grid-4 {
  grid-template-columns: repeat(4, 1fr);
}

.grid-3 {
  grid-template-columns: repeat(3, 1fr);
}

.chart-card {
  padding: 24px;
}

.stat-strip {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  padding: 24px;
}

.stat-item {
  text-align: center;
}

.stat-num {
  font-size: 28px;
  font-weight: 700;
  color: var(--primary);
}

.item {
  transition: transform 0.2s;
}

.item:hover {
  transform: translateY(-4px);
}

.cover {
  height: 150px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 17px;
  font-weight: 600;
  text-align: center;
  padding: 0 16px;
}

.cover-scenic {
  background: linear-gradient(135deg, #2980b9, #6dd5fa);
}

.cover-food {
  background: linear-gradient(135deg, #e67e22, #f5b041);
}

.cover-strategy {
  background: linear-gradient(135deg, #27ae60, #82e0aa);
}

.item-body {
  padding: 14px;
}

.item-title {
  font-weight: 600;
  margin-bottom: 6px;
}

@media (max-width: 900px) {
  .grid-4 {
    grid-template-columns: repeat(2, 1fr);
  }
  .grid-3 {
    grid-template-columns: 1fr;
  }
  .stat-strip {
    grid-template-columns: repeat(2, 1fr);
  }
  .quick-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
