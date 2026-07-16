import request from '@/utils/request'
import type { Demo } from '@/types/demo'
import type { ApiResult, PageData, HealthInfo } from '@/types'

/** 获取 Demo 列表（兼容旧接口，全量返回） */
export async function fetchDemos(): Promise<Demo[]> {
  const { data } = await request.get<ApiResult<PageData<Demo>>>('/api/demo', {
    params: { page: 1, size: 100 }
  })
  return data.data?.records || []
}

/** 分页查询 Demo */
export async function fetchDemoList(page: number, size: number, keyword?: string): Promise<PageData<Demo>> {
  const { data } = await request.get<ApiResult<PageData<Demo>>>('/api/demo', {
    params: { page, size, keyword: keyword || undefined }
  })
  return data.data!
}

/** 健康检查 */
export async function fetchHealth(): Promise<HealthInfo> {
  const { data } = await request.get<HealthInfo>('/actuator/health')
  return data
}
