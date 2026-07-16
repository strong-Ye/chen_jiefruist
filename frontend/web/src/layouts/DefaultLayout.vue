<script setup lang="ts">
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

const tabs = [
  { path: '/', name: 'home', icon: 'home-o', label: '首页' },
  { path: '/demo', name: 'demo', icon: 'notes-o', label: '演示' }
]

const active = computed(() => {
  const tab = tabs.find((t) => route.path === t.path)
  return tab?.name || 'home'
})

const onTabChange = (name: string) => {
  const tab = tabs.find((t) => t.name === name)
  if (tab) router.push(tab.path)
}

// 引入 computed
import { computed } from 'vue'
</script>

<template>
  <div class="layout">
    <router-view />
    <van-tabbar v-model="active" :placeholder="false" @change="onTabChange">
      <van-tabbar-item v-for="tab in tabs" :key="tab.name" :name="tab.name" :icon="tab.icon">
        {{ tab.label }}
      </van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<style scoped>
.layout {
  min-height: 100vh;
}
</style>
