<template>
  <div class="cover cover-image" :class="variantClass" :style="coverStyle">
    <img
      v-if="imageUrl && !imgError"
      class="cover-img"
      :src="imageUrl"
      :alt="title"
      @error="onImgError"
    />
    <div v-else class="cover-placeholder">
      <span class="cover-emoji">{{ emoji }}</span>
      <span class="cover-title">{{ title }}</span>
    </div>
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'

/**
 * 封面图组件：
 * - 存在可用真实图片时渲染 <img>；
 * - 图片加载失败、地址为空或为占位域名（example.com）时，回退到渐变占位 + 图标/标题。
 */
const props = defineProps({
  /** 图片地址，多张以逗号分隔时取第一张 */
  src: { type: String, default: '' },
  /** 标题（占位时展示） */
  title: { type: String, default: '' },
  /** 渐变配色：scenic / food / heritage / strategy / banner */
  variant: { type: String, default: 'scenic' },
  /** 占位图标 emoji */
  emoji: { type: String, default: '🏞️' }
})

const imgError = ref(false)

const gradients = {
  scenic: ['#2980b9', '#6dd5fa'],
  food: ['#e67e22', '#f5b041'],
  heritage: ['#8e44ad', '#c39bd3'],
  strategy: ['#27ae60', '#82e0aa'],
  banner: ['#c0392b', '#e67e22']
}

const imageUrl = computed(() => {
  const raw = (props.src || '').trim()
  if (!raw) return ''
  const first = raw.split(',')[0].trim()
  // 占位域名 example.com 视为不可用；http/https 地址与本地上传的相对路径（/uploads/...）均可用
  if (first.includes('example.com')) return ''
  return first
})

const coverStyle = computed(() => {
  const pair = gradients[props.variant] || gradients.scenic
  return { background: `linear-gradient(135deg, ${pair[0]}, ${pair[1]})` }
})

const variantClass = computed(() => `variant-${props.variant}`)

function onImgError() {
  imgError.value = true
}
</script>

<style scoped>
.cover-image {
  position: relative;
  width: 100%;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
}

.cover-img {
  position: absolute;
  inset: 0;
  width: 100%;
  height: 100%;
  object-fit: cover;
  display: block;
}

.cover-placeholder {
  position: relative;
  z-index: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
  padding: 0 16px;
  text-align: center;
}

.cover-emoji {
  font-size: 30px;
  line-height: 1;
}

.cover-title {
  font-weight: 600;
}
</style>
