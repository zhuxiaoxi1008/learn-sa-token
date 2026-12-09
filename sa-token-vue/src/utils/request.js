import router from '@/router'
import axios from 'axios'
import { ElMessage } from 'element-plus'

// 创建实例
const service = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 请求拦截器
service.interceptors.request.use(
  config => {
    // 可以在这里加 token 等请求头
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
service.interceptors.response.use(
  response => {
    if(response.data.code === 401) {
      ElMessage.error('登录过期，请重新登录')
      router.push('/login')
      return
    }

    if([5001].includes(response.data.code)) {
      return response.data
    }

    if(response.data.code !== 200) {
      return ElMessage.error(response.data.msg)
    }
    
    return response.data
  },
  error => {
    console.error('请求错误：', error)
    return Promise.reject(error)
  }
)

export default service
