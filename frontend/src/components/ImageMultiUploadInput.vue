<template>
  <div class="multi-upload">
    <div class="thumbs">
      <div class="thumb" v-for="(url, i) in items" :key="i">
        <img :src="url" alt="图集预览" />
        <button type="button" class="thumb-remove" title="移除" @click="remove(i)">×</button>
      </div>
      <div class="thumb thumb--empty" v-if="!items.length">暂无图片</div>
    </div>
    <div class="upload-actions">
      <label class="btn btn-outline btn-sm">
        {{ uploading ? '上传中…' : '选择图片（可多选）' }}
        <input type="file" accept="image/*" multiple hidden @change="onPick" />
      </label>
      <span class="hint">共 {{ items.length }} 张</span>
    </div>
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { adminUploadImage } from '@/api'
import { toast } from '@/store/toast'

const props = defineProps({
  modelValue: { type: String, default: '' }
})
const emit = defineEmits(['update:modelValue'])

const uploading = ref(false)

const items = computed({
  get() {
    return (props.modelValue || '')
      .split(',')
      .map((s) => s.trim())
      .filter(Boolean)
  },
  set(arr) {
    emit('update:modelValue', arr.join(','))
  }
})

function onPick(e) {
  const files = Array.from(e.target.files || [])
  if (!files.length) return
  uploadFiles(files)
  e.target.value = ''
}

async function uploadFiles(files) {
  uploading.value = true
  try {
    const next = [...items.value]
    for (const file of files) {
      const path = await adminUploadImage(file)
      if (path && !next.includes(path)) next.push(path)
    }
    items.value = next
    toast(`成功上传 ${files.length} 张图片`)
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    uploading.value = false
  }
}

function remove(index) {
  const next = items.value.slice()
  next.splice(index, 1)
  items.value = next
}
</script>

<style scoped>
.multi-upload {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.thumbs {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.thumb {
  position: relative;
  width: 96px;
  height: 72px;
  border: 1px dashed var(--border);
  border-radius: 6px;
  overflow: hidden;
  background: #faf7f2;
}

.thumb img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.thumb--empty {
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--text-light);
  font-size: 13px;
  border-style: solid;
}

.thumb-remove {
  position: absolute;
  top: 2px;
  right: 2px;
  width: 20px;
  height: 20px;
  border: none;
  border-radius: 50%;
  background: rgba(0, 0, 0, 0.55);
  color: #fff;
  font-size: 14px;
  line-height: 1;
  cursor: pointer;
}

.upload-actions {
  display: flex;
  gap: 8px;
  align-items: center;
}

.hint {
  font-size: 12px;
  color: var(--text-light);
}
</style>
