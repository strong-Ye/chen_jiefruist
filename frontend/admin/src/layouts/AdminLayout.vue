<script setup lang="ts">
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

const menuItems = [
  { path: '/dashboard', title: '仪表盘', icon: 'Odometer' },
  { path: '/demo', title: '数据管理', icon: 'Document' }
]

const activeMenu = computed(() => route.path)

const onMenuSelect = (path: string) => {
  router.push(path)
}
</script>

<template>
  <div class="admin-layout">
    <!-- 侧边栏 -->
    <aside class="sidebar">
      <div class="logo-area">
        <div class="logo-icon">🍊</div>
        <span class="logo-text">邻鲜优选</span>
      </div>
      <el-menu
        :default-active="activeMenu"
        background-color="#1d1e2c"
        text-color="#a6a7b3"
        active-text-color="#07c160"
        @select="onMenuSelect"
      >
        <el-menu-item v-for="item in menuItems" :key="item.path" :index="item.path">
          <el-icon><component :is="item.icon" /></el-icon>
          <template #title>{{ item.title }}</template>
        </el-menu-item>
      </el-menu>
      <div class="sidebar-footer">
        <span class="version">v1.0.0</span>
      </div>
    </aside>

    <!-- 主内容区 -->
    <div class="main-area">
      <header class="topbar">
        <div class="topbar-left">
          <span class="brand-text">邻鲜优选 · 管理后台</span>
        </div>
        <div class="topbar-right">
          <span class="status-tag online">已连通</span>
          <span class="health">localhost:8080</span>
        </div>
      </header>

      <main class="content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<style scoped>
.admin-layout {
  display: flex;
  min-height: 100vh;
}
.sidebar {
  width: 220px;
  background: #1d1e2c;
  display: flex;
  flex-direction: column;
  flex-shrink: 0;
}
.logo-area {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 18px 20px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.06);
}
.logo-icon {
  font-size: 24px;
}
.logo-text {
  font-size: 18px;
  font-weight: 700;
  color: #fff;
  white-space: nowrap;
}
.sidebar-footer {
  margin-top: auto;
  padding: 12px 20px;
  color: #6b6c7a;
  font-size: 12px;
}
.main-area {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: #f0f2f5;
  min-width: 0;
}
.topbar {
  height: 56px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.04);
  z-index: 10;
}
.brand-text {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
}
.topbar-right {
  display: flex;
  align-items: center;
  gap: 14px;
  font-size: 13px;
  color: #909399;
}
.status-tag {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 10px;
  font-size: 12px;
}
.status-tag.online {
  background: rgba(7, 193, 96, 0.12);
  color: #07c160;
}
.content {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}
</style>
