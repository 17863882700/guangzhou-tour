import { reactive } from 'vue'

/**
 * 轻量全局 toast：单例响应式队列，自动定时消失。
 * 用法：import { toast } from '@/store/toast'
 * toast('保存成功') / toast('操作失败', 'error')
 */
const state = reactive({ list: [] })
let seq = 0

export function toast(message, type = 'success', duration = 2200) {
  const id = ++seq
  state.list.push({ id, message, type })
  setTimeout(() => {
    const idx = state.list.findIndex((t) => t.id === id)
    if (idx > -1) state.list.splice(idx, 1)
  }, duration)
}

export function useToast() {
  return { state, toast }
}
