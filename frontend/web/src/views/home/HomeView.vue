<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { showToast } from 'vant'
import { fetchDemos, fetchHealth } from '@/api/demo'
import { useAppStore } from '@/stores/app'
import type { Demo } from '@/types/demo'

const store = useAppStore()
const demos = ref<Demo[]>([])
const loading = ref(true)
const errorMsg = ref('')

const load = async () => {
  loading.value = true
  errorMsg.value = ''
  try {
    const [list, health] = await Promise.all([fetchDemos(), fetchHealth()])
    demos.value = list
    store.setOnline(health.status)
  } catch (e: any) {
    store.setOffline()
    errorMsg.value = e?.message || '请求失败'
    showToast('后端连接失败，请确认后端与数据库已启动')
  } finally {
    loading.value = false
  }
}

onMounted(load)
</script>

<template>
  <div class="home-page">
    <!-- Hero 头部 -->
    <header class="hero">
      <div class="brand">邻鲜优选</div>
      <div class="subtitle">社区生鲜，新鲜到家</div>
    </header>

    <!-- 连接状态卡片 -->
    <section class="status-card">
      <div class="status-row">
        <span class="dot" :class="store.connected ? 'on' : 'off'" />
        <span class="status-text">后端{{ store.connected ? '已连通' : '未连通' }}</span>
        <span class="health">健康：{{ store.healthStatus }}</span>
      </div>
      <div v-if="errorMsg" class="err-msg">{{ errorMsg }}</div>
    </section>

    <!-- Demo 数据列表 -->
    <section class="demo-list">
      <div class="section-title">示例数据展示</div>
      <van-loading v-if="loading" class="center" color="#07C160" />
      <template v-else-if="demos.length">
        <van-cell-group inset>
          <van-cell v-for="item in demos" :key="item.id" :title="item.name" :label="item.remark">
            <template #value>
              <span class="time">{{ item.createdAt }}</span>
            </template>
          </van-cell>
        </van-cell-group>
      </template>
      <van-empty v-else description="暂无数据" />
    </section>
  </div>
</template>

<style scoped>
.home-page {
  min-height: 100vh;
  background: #f7f8fa;
}
.hero {
  background: linear-gradient(135deg, #07c160 0%, #1989fa 100%);
  color: #fff;
  padding: 40px 20px 32px;
  border-radius: 0 0 24px 24px;
}
.brand {
  font-size: 28px;
  font-weight: 700;
  letter-spacing: 2px;
}
.subtitle {
  margin-top: 8px;
  font-size: 14px;
  opacity: 0.85;
}
.status-card {
  margin: 16px;
  padding: 14px 16px;
  background: #fff;
  border-radius: 14px;
  box-shadow: 0 4px 16px rgba(7, 193, 96, 0.06);
}
.status-row {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 14px;
}
.dot {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  display: inline-block;
}
.dot.on {
  background: #07c160;
  box-shadow: 0 0 0 0 rgba(7, 193, 96, 0.6);
  animation: pulse 1.6s infinite;
}
.dot.off {
  background: #ee0a24;
}
@keyframes pulse {
  0% { box-shadow: 0 0 0 0 rgba(7, 193, 96, 0.6); }
  70% { box-shadow: 0 0 0 8px rgba(7, 193, 96, 0); }
  100% { box-shadow: 0 0 0 0 rgba(7, 193, 96, 0); }
}
.health {
  margin-left: auto;
  color: #969799;
  font-size: 13px;
}
.err-msg {
  margin-top: 8px;
  color: #ee0a24;
  font-size: 13px;
}
.demo-list {
  margin: 0 16px 20px;
}
.section-title {
  font-size: 15px;
  font-weight: 600;
  color: #323233;
  margin-bottom: 10px;
  padding-left: 4px;
}
.center {
  display: flex;
  justify-content: center;
  padding: 40px 0;
}
.time {
  font-size: 12px;
  color: #969799;
}
</style>
