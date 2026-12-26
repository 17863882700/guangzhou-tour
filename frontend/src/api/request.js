import axios from 'axios'

// 统一 axios 实例：baseURL 带 /api（与后端 context-path 对齐）
const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 请求拦截器：携带 token
request.interceptors.request.use((config) => {
  const token = localStorage.getItem('gz_token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

// 响应拦截器：解包后端 Result 结构 { code, message, data }
request.interceptors.response.use(
  (response) => {
    const res = response.data
    if (res.code === 200) {
      return res.data
    }
    return Promise.reject(new Error(res.message || '请求失败'))
  },
  (error) => {
    const body = error.response && error.response.data
    const message = (body && body.message) || error.message || '网络异常'
    return Promise.reject(new Error(message))
  }
)

export default request
