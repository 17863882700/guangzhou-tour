<template>
  <div class="gallery">
    <CoverImage :src="parsed[active]" :title="title" :variant="variant" :emoji="emoji" class="gallery-main" />
    <div class="gallery-thumbs" v-if="parsed.length > 1">
      <img
        v-for="(im, i) in parsed"
        :key="i"
        :src="im"
        class="thumb"
        :class="{ active: i === active }"
        @click="active = i"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import CoverImage from './CoverImage.vue'

/**
 * 多图画廊：主图 + 缩略图切换；图片不可用时由 CoverImage 兜底渐变占位。
 * images 为逗号分隔的图片地址字符串。
 */
const props = defineProps({
  images: { type: String, default: '' },
  title: { type: String, default: '' },
  variant: { type: String, default: 'scenic' },
  emoji: { type: String, default: '🏞️' }
})

const active = ref(0)

const parsed = computed(() =>
  (props.images || '')
    .split(',')
    .map((s) => s.trim())
    .filter((s) => s && !s.includes('example.com'))
)
</script>

<style scoped>
.gallery {
  width: 100%;
}

.gallery-main {
  height: 220px;
}

.gallery-thumbs {
  display: flex;
  gap: 8px;
  margin-top: 10px;
  flex-wrap: wrap;
}

.thumb {
  width: 72px;
  height: 56px;
  object-fit: cover;
  border-radius: 6px;
  cursor: pointer;
  border: 2px solid transparent;
}

.thumb.active {
  border-color: var(--primary);
}
</style>
