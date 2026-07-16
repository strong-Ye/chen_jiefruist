<script setup lang="ts">
import { onMounted, ref } from 'vue'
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
  } finally {
    loading.value = false
  }
}

onMounted(load)
</script>

<template>
  <div class="dashboard">
    <!-- 统计卡片 -->
    <el-row :gutter="16" class="stat-row">
      <el-col :span="8">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-inner">
            <div class="stat-icon" style="background: rgba(7,193,96,0.1)">📊</div>
            <div class="stat-info">
              <div class="stat-value">{{ demos.length }}</div>
              <div class="stat-label">Demo 记录数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-inner">
            <div class="stat-icon" style="background: rgba(25,137,250,0.1)">🔌</div>
            <div class="stat-info">
              <div class="stat-value" :style="{ color: store.connected ? '#07c160' : '#ee0a24' }">
                {{ store.connected ? 'UP' : 'DOWN' }}
              </div>
              <div class="stat-label">后端连接</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-inner">
            <div class="stat-icon" style="background: rgba(255,153,0,0.1)">🕐</div>
            <div class="stat-info">
              <div class="stat-value">{{ new Date().toLocaleDateString() }}</div>
              <div class="stat-label">今日日期</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 错误提示 -->
    <el-alert
      v-if="errorMsg"
      :title="errorMsg"
      type="error"
      :closable="false"
      show-icon
      class="error-alert"
    />

    <!-- 数据表格 -->
    <el-card shadow="hover" class="table-card">
      <template #header>
        <div class="card-header">
          <span>t_demo 数据</span>
          <span class="sub">接口 GET /api/demo · 数据源 MySQL</span>
        </div>
      </template>
      <el-table v-loading="loading" :data="demos" border stripe empty-text="暂无数据" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="名称" min-width="140" />
        <el-table-column prop="remark" label="备注" min-width="200" />
        <el-table-column prop="createdAt" label="创建时间" min-width="180" />
      </el-table>
    </el-card>
  </div>
</template>

<style scoped>
.dashboard {
  max-width: 1200px;
}
.stat-row {
  margin-bottom: 16px;
}
.stat-card {
  border-radius: 12px;
}
.stat-inner {
  display: flex;
  align-items: center;
  gap: 14px;
}
.stat-icon {
  font-size: 28px;
  width: 52px;
  height: 52px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.stat-value {
  font-size: 22px;
  font-weight: 700;
  color: #303133;
}
.stat-label {
  font-size: 13px;
  color: #909399;
  margin-top: 2px;
}
.error-alert {
  margin-bottom: 16px;
}
.table-card {
  border-radius: 12px;
}
.card-header {
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  font-weight: 600;
  font-size: 15px;
}
.sub {
  font-size: 12px;
  color: #c0c4cc;
  font-weight: 400;
}
</style>
