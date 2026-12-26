<template>
  <div>
    <div class="toolbar">
      <h3 class="section-title" style="margin:0">景点管理</h3>
      <button class="btn btn-primary" @click="openAdd">+ 新增景点</button>
    </div>

    <div class="card table-wrap">
      <table>
        <thead>
          <tr>
            <th>ID</th><th>名称</th><th>行政区</th><th>开放时间</th><th>门票(元)</th><th>热度</th><th>排序</th><th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in list" :key="item.id">
            <td>{{ item.id }}</td>
            <td>{{ item.name }}</td>
            <td>{{ item.district }}</td>
            <td>{{ item.openTime }}</td>
            <td>{{ item.ticketPrice }}</td>
            <td>{{ item.views }}</td>
            <td>{{ item.sort }}</td>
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
        <h4>{{ form.id ? '编辑景点' : '新增景点' }}</h4>
        <div class="form-grid">
          <label>名称<input v-model="form.name" /></label>
          <label>行政区<input v-model="form.district" /></label>
          <label>开放时间<input v-model="form.openTime" /></label>
          <label>门票(元)<input v-model.number="form.ticketPrice" type="number" /></label>
          <label>排序<input v-model.number="form.sort" type="number" /></label>
          <label class="full">介绍<textarea v-model="form.intro" rows="2"></textarea></label>
          <label class="full">亮点<input v-model="form.highlight" /></label>
          <label class="full">图集图片
            <ImageMultiUploadInput v-model="form.images" />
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
import { adminScenicList, adminScenicAdd, adminScenicUpdate, adminScenicDelete } from '@/api'
import { toast } from '@/store/toast'
import ImageMultiUploadInput from '@/components/ImageMultiUploadInput.vue'

const list = ref([])
const showModal = ref(false)
const form = ref(emptyForm())

function emptyForm() {
  return { id: null, name: '', district: '', openTime: '', ticketPrice: 0, highlight: '', images: '', intro: '', sort: 0, views: 0 }
}

async function load() {
  list.value = await adminScenicList() || []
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
  if (!form.value.name) {
    toast('名称不能为空', 'warning')
    return
  }
  try {
    if (form.value.id) {
      await adminScenicUpdate(form.value)
    } else {
      await adminScenicAdd(form.value)
    }
    showModal.value = false
    load()
    toast('保存成功')
  } catch (e) {
    toast(e.message, 'error')
  }
}

async function onDelete(item) {
  if (!confirm(`确定删除景点「${item.name}」？`)) return
  try {
    await adminScenicDelete(item.id)
    load()
    toast('删除成功')
  } catch (e) {
    toast(e.message, 'error')
  }
}

onMounted(load)
</script>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.table-wrap {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
  font-size: 14px;
}

th, td {
  padding: 12px 14px;
  border-bottom: 1px solid var(--border);
  text-align: left;
}

th {
  background: #faf7f2;
}

.ops {
  display: flex;
  gap: 8px;
}

.modal-mask {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.4);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 200;
}

.modal {
  width: 560px;
  padding: 24px;
}

.modal h4 {
  margin-bottom: 16px;
}

.form-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 14px;
}

label {
  font-size: 13px;
  color: var(--text-light);
}

label.full {
  grid-column: span 2;
}

input, textarea {
  width: 100%;
  margin-top: 4px;
  padding: 8px 10px;
  border: 1px solid var(--border);
  border-radius: 6px;
  font-family: inherit;
}

.modal-ops {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 20px;
}
</style>
