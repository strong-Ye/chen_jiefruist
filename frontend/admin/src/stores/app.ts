import { defineStore } from 'pinia'
import { ref } from 'vue'

/** B端全局应用状态 */
export const useAppStore = defineStore('app', () => {
  const connected = ref(false)
  const healthStatus = ref('未知')
  const sidebarCollapsed = ref(false)

  const setOnline = (status: string) => {
    connected.value = true
    healthStatus.value = status
  }

  const setOffline = () => {
    connected.value = false
    healthStatus.value = 'DOWN'
  }

  const toggleSidebar = () => {
    sidebarCollapsed.value = !sidebarCollapsed.value
  }

  return { connected, healthStatus, sidebarCollapsed, setOnline, setOffline, toggleSidebar }
})
