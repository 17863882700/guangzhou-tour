<template>
  <div class="toast-wrap">
    <div v-for="t in state.list" :key="t.id" class="toast" :class="t.type">
      <span class="toast-dot"></span>
      <span>{{ t.message }}</span>
    </div>
  </div>
</template>

<script setup>
import { useToast } from '@/store/toast'

const { state } = useToast()
</script>

<style scoped>
.toast-wrap {
  position: fixed;
  top: 24px;
  left: 50%;
  transform: translateX(-50%);
  z-index: 999;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
  pointer-events: none;
}

.toast {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 18px;
  border-radius: 8px;
  background: rgba(33, 33, 33, 0.92);
  color: #fff;
  font-size: 14px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.2);
  animation: toast-in 0.2s ease;
}

.toast-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #27ae60;
}

.toast.error .toast-dot {
  background: #e74c3c;
}

.toast.warning .toast-dot {
  background: #f39c12;
}

.toast.info .toast-dot {
  background: #2980b9;
}

@keyframes toast-in {
  from {
    opacity: 0;
    transform: translateY(-8px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}
</style>
