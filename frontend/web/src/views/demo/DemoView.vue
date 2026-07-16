<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { showToast } from 'vant'
import { fetchDemoList } from '@/api/demo'
import type { Demo } from '@/types/demo'
import type { PageData } from '@/types'

const demos = ref<Demo[]>([])
const loading = ref(true)
const page = ref(1)
const total = ref(0)
const keyword = ref('')

const load = async () => {
  loading.value = true
  try {
    const data: PageData<Demo> = await fetchDemoList(page.value, 10, keyword.value)
    demos.value = data.records
    total.value = data.total
  } catch (e: any) {
    showToast(e?.message || '加载失败')
  } finally {
    loading.value = false
  }
}

const onSearch = () => {
  page.value = 1
  load()
}

onMounted(load)
</script>

<template>
  <div class="demo-page">
    <header class="page-header">
      <h2>数据演示</h2>
      <p>分页查询 Demo 数据，支持搜索</p>
    </header>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <van-search v-model="keyword" placeholder="搜索名称..." @search="onSearch" />
    </div>

    <!-- 数据表格 -->
    <van-pull-refresh v-model="loading" @refresh="load">
      <van-loading v-if="loading && !demos.length" class="center" color="#07C160" />
      <template v-else-if="demos.length">
        <van-cell-group inset>
          <van-cell v-for="item in demos" :key="item.id" :title="item.name" :label="item.remark">
            <template #value>
              <span class="time">{{ item.createdAt }}</span>
            </template>
          </van-cell>
        </van-cell-group>
        <!-- 简易分页 -->
        <div class="pagination">
          <van-button size="small" :disabled="page <= 1" @click="page--; load()">上一页</van-button>
          <span class="page-info">{{ page }} / {{ Math.ceil(total / 10) || 1 }}</span>
          <van-button size="small" :disabled="page >= Math.ceil(total / 10)" @click="page++; load()">下一页</van-button>
        </div>
      </template>
      <van-empty v-else description="暂无数据" />
    </van-pull-refresh>
  </div>
</template>

<style scoped>
.demo-page {
  min-height: 100vh;
  background: #f7f8fa;
  padding-bottom: 60px;
}
.page-header {
  padding: 20px 16px 4px;
}
.page-header h2 {
  font-size: 20px;
  font-weight: 600;
  margin: 0;
}
.page-header p {
  color: #969799;
  font-size: 13px;
  margin: 4px 0 0;
}
.search-bar {
  padding: 0 8px;
}
.center {
  display: flex;
  justify-content: center;
  padding: 60px 0;
}
.time {
  font-size: 12px;
  color: #969799;
}
.pagination {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  padding: 16px 0;
}
.page-info {
  font-size: 14px;
  color: #646566;
}
</style>
