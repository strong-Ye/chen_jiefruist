<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { showToast } from 'vant'
import { fetchDemos, fetchHealth } from '@/api/demo'
import type { Demo } from '@/types/demo'

const demos = ref<Demo[]>([])
const loading = ref(true)
const connected = ref(false)
const healthStatus = ref('未知')
const errorMsg = ref('')

const load = async () => {
  loading.value = true
  errorMsg.value = ''
  try {
    const [list, health] = await Promise.all([fetchDemos(), fetchHealth()])
    demos.value = list
    connected.value = true
    healthStatus.value = health.status
  } catch (e: any) {
    connected.value = false
    healthStatus.value = 'DOWN'
    errorMsg.value = e?.message || '请求失败'
    showToast('后端连接失败，请确认后端与数据库已启动')
  } finally {
    loading.value = false
  }
}

onMounted(load)
</script>

<template>
  <div class="page">
    <header class="hero">
      <div class="brand">邻鲜优选</div>
      <div class="subtitle">C端 H5 · 连通性验证页</div>
    </header>

    <section class="status-card">
      <div class="status-row">
        <span class="dot" :class="connected ? 'on' : 'off'"></span>
        <span class="status-text">后端{{ connected ? '已连通' : '未连通' }}</span>
        <span class="health">健康检查：{{ healthStatus }}</span>
      </div>
      <div class="meta">接口 GET /api/demo · 数据源 MySQL · t_demo</div>
    </section>

    <section class="list">
      <van-loading v-if="loading" class="center" color="#07C160" />
      <template v-else>
        <van-empty v-if="!demos.length" description="暂无数据" />
        <van-cell-group v-else inset>
          <van-cell
            v-for="item in demos"
            :key="item.id"
            :title="item.name"
            :label="item.remark"
            :value="item.createdAt"
          />
        </van-cell-group>
      </template>
    </section>

    <p v-if="errorMsg" class="err">{{ errorMsg }}</p>

    <footer class="foot">端口 5173 · 仅用于链路验证，t_demo 后续可删除</footer>
  </div>
</template>

<style scoped>
.page {
  min-height: 100vh;
  background: #f7f8fa;
  font-family: 'PingFang SC', -apple-system, BlinkMacSystemFont, sans-serif;
  color: #323233;
  padding-bottom: 24px;
}
.hero {
  background: linear-gradient(135deg, #07c160 0%, #1989fa 100%);
  color: #fff;
  padding: 32px 20px 24px;
  border-radius: 0 0 20px 20px;
}
.brand {
  font-size: 24px;
  font-weight: 600;
}
.subtitle {
  margin-top: 6px;
  font-size: 13px;
  opacity: 0.9;
}
.status-card {
  margin: 16px;
  padding: 14px 16px;
  background: #fff;
  border-radius: 14px;
  box-shadow: 0 4px 16px rgba(7, 193, 96, 0.08);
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
  0% {
    box-shadow: 0 0 0 0 rgba(7, 193, 96, 0.6);
  }
  70% {
    box-shadow: 0 0 0 8px rgba(7, 193, 96, 0);
  }
  100% {
    box-shadow: 0 0 0 0 rgba(7, 193, 96, 0);
  }
}
.health {
  margin-left: auto;
  color: #969799;
  font-size: 13px;
}
.meta {
  margin-top: 8px;
  color: #969799;
  font-size: 12px;
}
.list {
  margin: 0 16px;
}
.center {
  display: flex;
  justify-content: center;
  padding: 40px 0;
}
.err {
  margin: 12px 16px;
  color: #ee0a24;
  font-size: 13px;
}
.foot {
  margin-top: 20px;
  text-align: center;
  color: #c8c9cc;
  font-size: 12px;
}
</style>
