import axios from 'axios'
import { ElMessage } from 'element-plus'

const http = axios.create({
  baseURL: import.meta.env.VITE_API_BASE || 'http://localhost:8080',
  timeout: 10000
})

const getCookie = (name) => {
  const matched = document.cookie.match(new RegExp(`(^| )${name}=([^;]+)`))
  return matched ? decodeURIComponent(matched[2]) : ''
}

http.interceptors.request.use((config) => {
  const token = localStorage.getItem('token')
  if (token) config.headers.Authorization = `Bearer ${token}`
  const csrf = getCookie('XSRF-TOKEN')
  if (csrf) config.headers['X-XSRF-TOKEN'] = csrf
  return config
})

http.interceptors.response.use(
  (resp) => resp,
  (error) => {
    ElMessage.error(error.response?.data?.message || '请求失败')
    return Promise.reject(error)
  }
)

export default http
