<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { fetchDemoList } from '@/api/demo'
import type { Demo } from '@/types/demo'
import type { PageData } from '@/types'

const demos = ref<Demo[]>([])
const loading = ref(true)
const page = ref(1)
const pageSize = ref(10)
const total = ref(0)
const keyword = ref('')

const load = async () => {
  loading.value = true
  try {
    const data: PageData<Demo> = await fetchDemoList(page.value, pageSize.value, keyword.value)
    demos.value = data.records
    total.value = data.total
  } catch (e: any) {
    ElMessage.error(e?.message || '加载失败')
  } finally {
    loading.value = false
  }
}

const onSearch = () => {
  page.value = 1
  load()
}

const onSizeChange = (size: number) => {
  pageSize.value = size
  load()
}

const onPageChange = (p: number) => {
  page.value = p
  load()
}

onMounted(load)
</script>

<template>
  <div class="demo-manage">
    <el-card shadow="hover" class="card">
      <template #header>
        <div class="card-header">
          <span>数据管理</span>
          <span class="sub">分页查询 + 关键词搜索</span>
        </div>
      </template>

      <!-- 搜索栏 -->
      <div class="toolbar">
        <el-input
          v-model="keyword"
          placeholder="搜索名称..."
          clearable
          style="width: 240px"
          @keyup.enter="onSearch"
          @clear="onSearch"
        >
          <template #prefix><el-icon><Search /></el-icon></template>
        </el-input>
        <el-button type="primary" @click="onSearch">搜索</el-button>
      </div>

      <!-- 数据表格 -->
      <el-table v-loading="loading" :data="demos" border stripe empty-text="暂无数据" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="名称" min-width="150" />
        <el-table-column prop="remark" label="备注" min-width="220" />
        <el-table-column prop="createdAt" label="创建时间" width="190" />
      </el-table>

      <!-- 分页 -->
      <div class="pagination-wrap">
        <el-pagination
          v-model:current-page="page"
          v-model:page-size="pageSize"
          :total="total"
          :page-sizes="[5, 10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="onSizeChange"
          @current-change="onPageChange"
        />
      </div>
    </el-card>
  </div>
</template>

<style scoped>
.demo-manage {
  max-width: 1200px;
}
.card {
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
.toolbar {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
}
.pagination-wrap {
  display: flex;
  justify-content: flex-end;
  margin-top: 16px;
}
</style>
