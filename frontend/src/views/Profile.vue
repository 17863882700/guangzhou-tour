<template>
  <div class="profile-page container">
    <div class="card profile-box">
      <h3 class="section-title">个人资料</h3>

      <div class="avatar-row">
        <img v-if="avatarUsable" :src="form.avatar" alt="头像" class="avatar-big" />
        <span v-else class="avatar-big avatar--fallback">{{ firstChar }}</span>
        <div>
          <p class="muted">登录名：{{ auth.username }}</p>
          <p class="muted">角色：{{ auth.role === 'ADMIN' ? '管理员' : '游客' }}</p>
        </div>
      </div>

      <label class="field">昵称
        <input v-model="form.nickname" placeholder="请输入昵称" />
      </label>

      <label class="field">头像
        <ImageUploadInput v-model="form.avatar" :upload-fn="uploadAvatar" />
      </label>

      <div class="actions">
        <button class="btn btn-outline" @click="router.push('/')">返回首页</button>
        <button class="btn btn-primary" :disabled="saving" @click="onSave">
          {{ saving ? '保存中…' : '保存资料' }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getMe, updateProfile, uploadAvatar } from '@/api'
import auth, { setLogin } from '@/store/auth'
import { toast } from '@/store/toast'
import ImageUploadInput from '@/components/ImageUploadInput.vue'

const router = useRouter()
const saving = ref(false)
const form = ref({ nickname: '', avatar: '' })

const avatarUsable = computed(() => {
  const raw = (form.value.avatar || '').trim()
  return !!raw && !raw.includes('example.com')
})

const firstChar = computed(() => (form.value.nickname || auth.nickname || auth.username || '游').slice(0, 1))

onMounted(async () => {
  try {
    const me = await getMe()
    form.value = { nickname: me.nickname || '', avatar: me.avatar || '' }
    setLogin({ ...auth, ...me })
  } catch (e) {
    // 已用本地缓存兜底
    form.value = { nickname: auth.nickname, avatar: auth.avatar }
  }
})

async function onSave() {
  saving.value = true
  try {
    const me = await updateProfile({
      nickname: form.value.nickname.trim(),
      avatar: form.value.avatar.trim()
    })
    setLogin({ ...auth, ...me })
    toast('资料已保存')
  } catch (e) {
    toast(e.message, 'error')
  } finally {
    saving.value = false
  }
}
</script>

<style scoped>
.profile-page {
  max-width: 640px;
  margin: 30px auto;
}

.profile-box {
  padding: 24px;
}

.avatar-row {
  display: flex;
  align-items: center;
  gap: 16px;
  margin: 16px 0 22px;
}

.avatar-big {
  width: 72px;
  height: 72px;
  border-radius: 50%;
  object-fit: cover;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 28px;
  font-weight: 600;
}

.avatar--fallback {
  background: linear-gradient(135deg, #2980b9, #6dd5fa);
}

.field {
  display: block;
  font-size: 13px;
  color: var(--text-light);
  margin-bottom: 16px;
}

.field input {
  width: 100%;
  margin-top: 4px;
  padding: 8px 10px;
  border: 1px solid var(--border);
  border-radius: 6px;
  font-family: inherit;
}

.actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 10px;
}
</style>
