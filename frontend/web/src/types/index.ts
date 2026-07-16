/** 统一 API 响应格式（与后端 Result<T> 对应） */
export interface ApiResult<T = unknown> {
  code: number
  message: string
  data: T
  timestamp: number
}

/** 分页响应 */
export interface PageData<T> {
  page: number
  size: number
  total: number
  pages: number
  records: T[]
}

/** 健康检查 */
export interface HealthInfo {
  status: string
  components?: Record<string, { status: string; details?: Record<string, unknown> }>
}
