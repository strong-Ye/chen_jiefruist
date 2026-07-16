import axios, { AxiosError, InternalAxiosRequestConfig, AxiosResponse } from 'axios'
import { showToast } from 'vant'
import type { ApiResult } from '@/types'

/** 创建 Axios 实例，配置 baseURL、超时等 */
const request = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || '',
  timeout: 15000,
  headers: { 'Content-Type': 'application/json' }
})

/** 请求拦截器：可在此注入 Token、loading 等 */
request.interceptors.request.use(
  (config: InternalAxiosRequestConfig) => {
    // TODO: 从 store 读取 token 并注入
    // const token = useAppStore().token
    // if (token) config.headers.Authorization = `Bearer ${token}`
    return config
  },
  (error: AxiosError) => Promise.reject(error)
)

/** 响应拦截器：统一处理 Result 格式 + 业务错误 + 网络异常 */
request.interceptors.response.use(
  (response: AxiosResponse<ApiResult>) => {
    const res = response.data
    // 后端统一返回 Result 格式，code !== 200 为业务异常
    if (res.code && res.code !== 200) {
      showToast(res.message || '请求失败')
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    // 返回 data 字段，调用方无需再解构
    return response
  },
  (error: AxiosError) => {
    const status = error.response?.status
    let msg = '网络异常，请稍后重试'
    if (status === 401) msg = '未登录或登录已过期'
    else if (status === 403) msg = '无权限访问'
    else if (status === 404) msg = '请求的资源不存在'
    else if (status === 500) msg = '服务器异常，请稍后重试'
    else if (status === 502 || status === 503) msg = '服务暂时不可用'
    showToast(msg)
    return Promise.reject(error)
  }
)

export default request
