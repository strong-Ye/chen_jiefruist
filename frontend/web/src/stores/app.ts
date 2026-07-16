import { defineStore } from 'pinia'
import { ref } from 'vue'

/** 全局应用状态（C 端） */
export const useAppStore = defineStore('app', () => {
  const connected = ref(false)
  const healthStatus = ref('未知')

  const setOnline = (status: string) => {
    connected.value = true
    healthStatus.value = status
  }

  const setOffline = () => {
    connected.value = false
    healthStatus.value = 'DOWN'
  }

  return { connected, healthStatus, setOnline, setOffline }
})
