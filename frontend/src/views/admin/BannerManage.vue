<template>
  <div>
    <div class="toolbar">
      <h3 class="section-title" style="margin:0">轮播管理</h3>
      <button class="btn btn-primary" @click="openAdd">+ 新增轮播</button>
    </div>

    <div class="card table-wrap">
      <table>
        <thead>
          <tr><th>ID</th><th>标题</th><th>大图地址</th><th>跳转链接</th><th>排序</th><th>状态</th><th>操作</th></tr>
        </thead>
        <tbody>
          <tr v-for="item in list" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.title }}</td>
            <td class="link">{{ item.imageUrl }}</td>
            <td class="link">{{ item.linkUrl }}</td>
            <td>{{ item.sort }}</td>
            <td>
              <span class="tag" :class="item.enabled === 1 ? 'on' : 'off'">
                {{ item.enabled === 1 ? '启用' : '停用' }}
              </span>
            </td>
            <td class="ops">
              <button class="btn btn-outline btn-sm" @click="openEdit(item)">编辑</button>
              <button class="btn btn-danger btn-sm" @click="onDelete(item)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="modal-mask" v-if="showModal" @click.self="showModal = false">
      <div class="card modal">
        <h4>{{ form.id ? '编辑轮播' : '新增轮播' }}</h4>
        <div class="form-grid">
          <label class="full">标题<input v-model="form.title" /></label>
          <label class="full">轮播大图
            <ImageUploadInput v-model="form.imageUrl" />
          </label>
          <label>跳转链接<input v-model="form.linkUrl" /></label>
          <label>排序<input v-model.number="form.sort" type="number" /></label>
          <label>状态
            <select v-model.number="form.enabled">
              <option :value="1">启用</option>
              <option :value="0">停用</option>
            </select>
          </label>
        </div>
        <div class="modal-ops">
          <button class="btn btn-outline" @click="showModal = false">取消</button>
          <button class="btn btn-primary" @click="onSave">保存</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { adminBannerList, adminBannerAdd, adminBannerUpdate, adminBannerDelete } from '@/api'
import { toast } from '@/store/toast'
import ImageUploadInput from '@/components/ImageUploadInput.vue'

const list = ref([])
const showModal = ref(false)
const form = ref(emptyForm())

function emptyForm() {
  return { id: null, title: '', imageUrl: '', linkUrl: '', sort: 0, enabled: 1 }
}

async function load() {
  list.value = await adminBannerList() || []
}

function openAdd() {
  form.value = emptyForm()
  showModal.value = true
}

function openEdit(item) {
  form.value = { ...item }
  showModal.value = true
}

async function onSave() {
  if (!form.value.imageUrl) {
    toast('大图地址不能为空', 'warning')
    return
  }
  try {
    if (form.value.id) await adminBannerUpdate(form.value)
    else await adminBannerAdd(form.value)
    showModal.value = false
    load()
    toast('保存成功')
  } catch (e) {
    toast(e.message, 'error')
  }
}

async function onDelete(item) {
  if (!confirm(`确定删除轮播「${item.title}」？`)) return
  try {
    await adminBannerDelete(item.id)
    load()
    toast('删除成功')
  } catch (e) {
    toast(e.message, 'error')
  }
}

onMounted(load)
</script>

<style scoped>
.toolbar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.table-wrap { overflow-x: auto; }
table { width: 100%; border-collapse: collapse; font-size: 14px; }
th, td { padding: 12px 14px; border-bottom: 1px solid var(--border); text-align: left; }
th { background: #faf7f2; }
.link { max-width: 200px; word-break: break-all; }
.ops { display: flex; gap: 8px; }
.tag.off { background: #eee; color: var(--text-light); }
.modal-mask { position: fixed; inset: 0; background: rgba(0,0,0,0.4); display: flex; align-items: center; justify-content: center; z-index: 200; }
.modal { width: 520px; padding: 24px; }
.modal h4 { margin-bottom: 16px; }
.form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 14px; }
label { font-size: 13px; color: var(--text-light); }
label.full { grid-column: span 2; }
input, select { width: 100%; margin-top: 4px; padding: 8px 10px; border: 1px solid var(--border); border-radius: 6px; font-family: inherit; }
.modal-ops { display: flex; justify-content: flex-end; gap: 10px; margin-top: 20px; }
</style>
