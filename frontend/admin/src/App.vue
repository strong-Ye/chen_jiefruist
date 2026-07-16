<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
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
    ElMessage.error('后端连接失败，请确认后端与数据库已启动')
  } finally {
    loading.value = false
  }
}

onMounted(load)
</script>

<template>
  <div class="layout">
    <header class="topbar">
      <div class="left">
        <span class="brand">邻鲜优选</span>
        <span class="tag">B端管理后台 · 连通性验证</span>
      </div>
      <div class="right">
        <span class="badge" :class="connected ? 'on' : 'off'">
          <span class="dot"></span>
          后端{{ connected ? '已连通' : '未连通' }}
        </span>
        <span class="health">健康检查：{{ healthStatus }}</span>
      </div>
    </header>

    <main class="content">
      <el-card class="panel" shadow="hover">
        <template #header>
          <div class="panel-head">
            <span>t_demo 数据</span>
            <span class="hint">接口 GET /api/demo · 数据源 MySQL</span>
          </div>
        </template>

        <el-alert
          v-if="errorMsg"
          :title="errorMsg"
          type="error"
          :closable="false"
          show-icon
          class="mb"
        />

        <el-table
          v-loading="loading"
          :data="demos"
          border
          stripe
          empty-text="暂无数据"
          style="width: 100%"
        >
          <el-table-column prop="id" label="ID" width="90" />
          <el-table-column prop="name" label="名称" min-width="140" />
          <el-table-column prop="remark" label="备注" min-width="200" />
          <el-table-column prop="createdAt" label="创建时间" min-width="200" />
        </el-table>
      </el-card>
    </main>

    <footer class="foot">端口 5174 · 仅用于链路验证，t_demo 后续可删除</footer>
  </div>
</template>

<style scoped>
.layout {
  min-height: 100vh;
  background: #f7f8fa;
  font-family: 'PingFang SC', -apple-system, BlinkMacSystemFont, sans-serif;
  color: #323233;
}
.topbar {
  height: 60px;
  background: #fff;
  border-bottom: 1px solid #ebeef5;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
}
.left {
  display: flex;
  align-items: baseline;
  gap: 12px;
}
.brand {
  font-size: 20px;
  font-weight: 600;
  background: linear-gradient(135deg, #07c160, #1989fa);
  -webkit-background-clip: text;
  background-clip: text;
  -webkit-text-fill-color: transparent;
}
.tag {
  color: #969799;
  font-size: 13px;
}
.right {
  display: flex;
  align-items: center;
  gap: 16px;
  font-size: 13px;
  color: #969799;
}
.badge {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 4px 12px;
  border-radius: 999px;
  font-size: 13px;
}
.badge.on {
  background: rgba(7, 193, 96, 0.12);
  color: #07c160;
}
.badge.off {
  background: rgba(238, 10, 36, 0.12);
  color: #ee0a24;
}
.dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: currentColor;
}
.badge.on .dot {
  animation: pulse 1.6s infinite;
}
@keyframes pulse {
  0% {
    box-shadow: 0 0 0 0 rgba(7, 193, 96, 0.6);
  }
  70% {
    box-shadow: 0 0 0 6px rgba(7, 193, 96, 0);
  }
  100% {
    box-shadow: 0 0 0 0 rgba(7, 193, 96, 0);
  }
}
.content {
  padding: 24px;
  display: flex;
  justify-content: center;
}
.panel {
  width: 100%;
  max-width: 960px;
  border-radius: 12px;
}
.panel-head {
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  font-weight: 600;
}
.hint {
  font-size: 12px;
  color: #c0c4cc;
  font-weight: 400;
}
.mb {
  margin-bottom: 16px;
}
.foot {
  text-align: center;
  color: #c8c9cc;
  font-size: 12px;
  padding: 16px 0 24px;
}
</style>
