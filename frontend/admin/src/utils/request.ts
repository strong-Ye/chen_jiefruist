import axios, { AxiosError, InternalAxiosRequestConfig, AxiosResponse } from 'axios'
import { ElMessage } from 'element-plus'
import type { ApiResult } from '@/types'

/** 创建 Axios 实例 */
const request = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || '',
  timeout: 15000,
  headers: { 'Content-Type': 'application/json' }
})

/** 请求拦截器 */
request.interceptors.request.use(
  (config: InternalAxiosRequestConfig) => {
    // TODO: 注入 Token
    return config
  },
  (error: AxiosError) => Promise.reject(error)
)

/** 响应拦截器：统一解包 Result + 业务错误 + HTTP 错误 */
request.interceptors.response.use(
  (response: AxiosResponse<ApiResult>) => {
    const res = response.data
    if (res.code && res.code !== 200) {
      ElMessage.error(res.message || '请求失败')
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    return response
  },
  (error: AxiosError) => {
    const status = error.response?.status
    const msgMap: Record<number, string> = {
      401: '未登录或登录已过期',
      403: '无权限访问',
      404: '请求的资源不存在',
      500: '服务器异常，请稍后重试',
      502: '服务暂时不可用',
      503: '服务暂时不可用'
    }
    ElMessage.error(msgMap[status || 0] || '网络异常，请稍后重试')
    return Promise.reject(error)
  }
)

export default request
