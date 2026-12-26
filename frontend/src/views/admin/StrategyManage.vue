<template>
  <div>
    <div class="toolbar">
      <h3 class="section-title" style="margin:0">攻略管理</h3>
      <button class="btn btn-primary" @click="openAdd">+ 新增攻略</button>
    </div>

    <div class="card table-wrap">
      <table>
        <thead>
          <tr><th>ID</th><th>标题</th><th>作者</th><th>阅读量</th><th>状态</th><th>操作</th></tr>
        </thead>
        <tbody>
          <tr v-for="item in list" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.title }}</td>
            <td>{{ item.author }}</td>
            <td>{{ item.views }}</td>
            <td>
              <span class="tag" :class="item.publishStatus === 1 ? 'on' : 'off'">
                {{ item.publishStatus === 1 ? '已发布' : '草稿' }}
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
        <h4>{{ form.id ? '编辑攻略' : '新增攻略' }}</h4>
        <div class="form-grid">
          <label class="full">标题<input v-model="form.title" /></label>
          <label>作者<input v-model="form.author" /></label>
          <label>封面图
            <ImageUploadInput v-model="form.cover" />
          </label>
          <label>状态
            <select v-model.number="form.publishStatus">
              <option :value="1">已发布</option>
              <option :value="0">草稿</option>
            </select>
          </label>
          <label class="full">正文<textarea v-model="form.content" rows="5"></textarea></label>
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
import { adminStrategyList, adminStrategyAdd, adminStrategyUpdate, adminStrategyDelete } from '@/api'
import { toast } from '@/store/toast'
import ImageUploadInput from '@/components/ImageUploadInput.vue'

const list = ref([])
const showModal = ref(false)
const form = ref(emptyForm())

function emptyForm() {
  return { id: null, title: '', cover: '', content: '', author: '', views: 0, publishStatus: 1 }
}

async function load() {
  list.value = await adminStrategyList() || []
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
  if (!form.value.title) {
    toast('标题不能为空', 'warning')
    return
  }
  try {
    if (form.value.id) await adminStrategyUpdate(form.value)
    else await adminStrategyAdd(form.value)
    showModal.value = false
    load()
    toast('保存成功')
  } catch (e) {
    toast(e.message, 'error')
  }
}

async function onDelete(item) {
  if (!confirm(`确定删除攻略「${item.title}」？`)) return
  try {
    await adminStrategyDelete(item.id)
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
.ops { display: flex; gap: 8px; }
.tag.off { background: #eee; color: var(--text-light); }
.modal-mask { position: fixed; inset: 0; background: rgba(0,0,0,0.4); display: flex; align-items: center; justify-content: center; z-index: 200; }
.modal { width: 560px; padding: 24px; }
.modal h4 { margin-bottom: 16px; }
.form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 14px; }
label { font-size: 13px; color: var(--text-light); }
label.full { grid-column: span 2; }
input, textarea, select { width: 100%; margin-top: 4px; padding: 8px 10px; border: 1px solid var(--border); border-radius: 6px; font-family: inherit; }
.modal-ops { display: flex; justify-content: flex-end; gap: 10px; margin-top: 20px; }
</style>
