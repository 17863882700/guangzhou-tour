<template>
  <div>
    <h3 class="section-title">后台概览</h3>
    <div class="stat-grid">
      <div class="card stat" v-for="s in stats" :key="s.label">
        <div class="num">{{ s.value }}</div>
        <div class="muted">{{ s.label }}</div>
      </div>
    </div>
    <p class="muted tip">从左侧菜单进入各内容模块进行新增、编辑、删除与评论审核。</p>

    <h3 class="section-title" style="margin-top:28px">景点访问热度 Top 5</h3>
    <div class="card chart-card" v-if="hotRank.length">
      <BarChart :items="hotRank" />
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { adminScenicList, adminFoodList, adminHeritageList, adminStrategyList, adminBannerList, adminNoticeList, adminCommentList } from '@/api'
import BarChart from '@/components/BarChart.vue'

const stats = ref([
  { label: '景点', value: 0 },
  { label: '美食', value: 0 },
  { label: '非遗', value: 0 },
  { label: '攻略', value: 0 },
  { label: '轮播图', value: 0 },
  { label: '公告', value: 0 },
  { label: '待审核评论', value: 0 }
])

const scenicList = ref([])

const hotRank = computed(() =>
  [...scenicList.value]
    .sort((a, b) => (b.views || 0) - (a.views || 0))
    .slice(0, 5)
    .map((s) => ({ name: s.name, value: s.views || 0 }))
)

onMounted(async () => {
  try {
    const [scenic, food, heritage, strategy, banner, notice, comments] = await Promise.all([
      adminScenicList(), adminFoodList(), adminHeritageList(), adminStrategyList(),
      adminBannerList(), adminNoticeList(), adminCommentList()
    ])
    scenicList.value = scenic || []
    stats.value[0].value = (scenic || []).length
    stats.value[1].value = (food || []).length
    stats.value[2].value = (heritage || []).length
    stats.value[3].value = (strategy || []).length
    stats.value[4].value = (banner || []).length
    stats.value[5].value = (notice || []).length
    stats.value[6].value = (comments || []).filter((c) => c.status === 0).length
  } catch (e) {
    console.error(e)
  }
})
</script>

<style scoped>
.stat-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.stat {
  padding: 24px;
  text-align: center;
}

.num {
  font-size: 30px;
  font-weight: 700;
  color: var(--primary);
}

.tip {
  margin-top: 24px;
}

.chart-card {
  padding: 24px;
}
</style>
