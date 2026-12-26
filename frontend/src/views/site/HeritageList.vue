<template>
  <div class="container section">
    <h3 class="section-title">非遗文化</h3>
    <div class="grid grid-2">
      <div class="card item" v-for="h in list" :key="h.id">
        <CoverImage :src="h.image" :title="h.name" variant="heritage" emoji="🎭" />
        <video v-if="videoUrl(h)" class="heritage-video" :src="videoUrl(h)" controls preload="none"></video>
        <div class="item-body">
          <div class="item-title">{{ h.name }} <span class="tag">{{ h.category }}</span></div>
          <p class="intro">{{ h.intro }}</p>
          <div class="timeline" v-if="timelineSteps(h).length">
            <div class="step" v-for="(t, i) in timelineSteps(h)" :key="i">
              <span class="dot"></span>
              <span class="step-text">{{ t }}</span>
              <span class="arrow" v-if="i < timelineSteps(h).length - 1">→</span>
            </div>
          </div>
        </div>
      </div>
    </div>
    <p class="muted empty" v-if="!list.length">暂无非遗记录</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getHeritageList } from '@/api'
import CoverImage from '@/components/CoverImage.vue'

const list = ref([])

function videoUrl(h) {
  const raw = (h.videoUrl || '').trim()
  if (!raw) return ''
  if (!/^https?:\/\//i.test(raw) || raw.includes('example.com')) return ''
  return raw
}

function timelineSteps(h) {
  return (h.timeline || '').split('→').map((s) => s.trim()).filter(Boolean)
}

onMounted(async () => {
  try {
    list.value = await getHeritageList() || []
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
  height: 160px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 22px;
  font-weight: 700;
  background: linear-gradient(135deg, #8e44ad, #c39bd3);
}

.item-body {
  padding: 18px;
}

.heritage-video {
  width: 100%;
  max-height: 180px;
  background: #000;
  display: block;
}

.item-title {
  font-weight: 600;
  margin-bottom: 8px;
}

.intro {
  margin: 8px 0;
  font-size: 14px;
}

.timeline {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 6px;
  margin-top: 10px;
  padding: 10px 12px;
  background: #faf6ff;
  border-radius: 8px;
}

.step {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: var(--text);
}

.step .dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #8e44ad;
  flex: none;
}

.step .arrow {
  color: var(--text-light);
  margin-left: 6px;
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
