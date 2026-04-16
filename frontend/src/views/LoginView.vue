<template>
  <el-card style="max-width:420px;margin:80px auto">
    <h3>登录系统</h3>
    <el-form :model="form">
      <el-form-item label="用户名"><el-input v-model="form.username" /></el-form-item>
      <el-form-item label="密码"><el-input v-model="form.password" show-password /></el-form-item>
      <el-button type="primary" @click="login" style="width:100%">登录</el-button>
    </el-form>
  </el-card>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import http from '../api/http'

const router = useRouter()
const form = reactive({ username: 'admin', password: 'Admin@123' })
const login = async () => {
  const { data } = await http.post('/api/auth/login', form)
  localStorage.setItem('token', data.token)
  ElMessage.success('登录成功')
  router.push('/')
}
</script>
