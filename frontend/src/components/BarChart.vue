<template>
  <div class="bar-chart">
    <div v-for="(item, i) in items" :key="i" class="bar-row">
      <span class="bar-name">{{ item.name }}</span>
      <div class="bar-track">
        <div class="bar-fill" :style="{ width: percent(item.value) }"></div>
      </div>
      <span class="bar-value">{{ item.value }}</span>
    </div>
    <p class="bar-empty" v-if="!items.length">暂无数据</p>
  </div>
</template>

<script setup>
import { computed } from 'vue'

/**
 * 轻量横向柱状图（纯 CSS，无图表库依赖）
 * items: [{ name: '名称', value: 数值 }]
 */
const props = defineProps({
  items: { type: Array, default: () => [] }
})

const max = computed(() => Math.max(1, ...props.items.map((x) => x.value || 0)))

function percent(value) {
  return Math.round(((value || 0) / max.value) * 100) + '%'
}
</script>

<style scoped>
.bar-chart {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.bar-row {
  display: grid;
  grid-template-columns: 110px 1fr 56px;
  align-items: center;
  gap: 12px;
}

.bar-name {
  font-size: 14px;
  color: var(--text);
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.bar-track {
  height: 16px;
  background: #eef2f5;
  border-radius: 8px;
  overflow: hidden;
}

.bar-fill {
  height: 100%;
  border-radius: 8px;
  background: linear-gradient(135deg, #2980b9, #6dd5fa);
}

.bar-value {
  font-size: 13px;
  color: var(--text-light);
  text-align: right;
}

.bar-empty {
  text-align: center;
  color: var(--text-light);
}

@media (max-width: 600px) {
  .bar-row {
    grid-template-columns: 80px 1fr 48px;
  }
}
</style>
