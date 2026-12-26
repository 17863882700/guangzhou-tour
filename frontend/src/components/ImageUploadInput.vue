<template>
  <div class="upload-input">
    <div class="preview" v-if="usable">
      <img :src="modelValue" alt="预览" />
    </div>
    <div class="preview preview--empty" v-else>暂无图片</div>
    <div class="upload-actions">
      <label class="btn btn-outline btn-sm">
        {{ uploading ? '上传中…' : '选择图片上传' }}
        <input type="file" accept="image/*" hidden @change="onPick" />
      </label>
      <button v-if="usable" type="button" class="btn btn-outline btn-sm" @click="clear">移除</button>
    </div>
    <input type="hidden" :value="modelValue" />
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { adminUploadImage } from '@/api'
import { toast } from '@/store/toast'

const props = defineProps({
  modelValue: { type: String, default: '' },
  uploadFn: { type: Function, default: null }
})
const emit = defineEmits(['update:modelValue'])

const uploading = ref(false)

const usable = computed(() => {
  const url = (props.modelValue || '').trim()
  return !!url && !url.includes('example.com')
})

function onPick(e) {
  const file = e.target.files && e.target.files[0]
  if (!file) return
  uploadImage(file)
  e.target.value = ''
}

async function uploadImage(file) {
  uploading.value = true
  try {
    const caller = props.uploadFn || adminUploadImage
    const path = await caller(file)
    emit('update:modelValue', path)
    toast('图片上传成功')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    uploading.value = false
  }
}

function clear() {
  emit('update:modelValue', '')
}
</script>

<style scoped>
.upload-input {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.preview {
  width: 100%;
  height: 120px;
  border: 1px dashed var(--border);
  border-radius: 6px;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #faf7f2;
}

.preview img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.preview--empty {
  color: var(--text-light);
  font-size: 13px;
}

.upload-actions {
  display: flex;
  gap: 8px;
  align-items: center;
}
</style>
