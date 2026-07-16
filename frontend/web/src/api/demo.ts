import axios from 'axios'
import type { Demo, HealthInfo } from '@/types/demo'

// 开发期经 Vite 代理转发到后端（见 vite.config.ts）
export async function fetchDemos(): Promise<Demo[]> {
  const { data } = await axios.get<Demo[]>('/api/demo')
  return data
}

export async function fetchHealth(): Promise<HealthInfo> {
  const { data } = await axios.get<HealthInfo>('/actuator/health')
  return data
}
