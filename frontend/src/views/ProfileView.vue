<template>
  <el-card>
    <el-form :model="profile" label-width="120px">
      <el-form-item label="用户名"><el-input v-model="profile.username" disabled /></el-form-item>
      <el-form-item label="姓名"><el-input v-model="profile.realName" /></el-form-item>
      <el-form-item label="邮箱"><el-input v-model="profile.email" /></el-form-item>
      <el-form-item label="电话"><el-input v-model="profile.phone" /></el-form-item>
      <el-button type="primary" @click="save">保存信息</el-button>
    </el-form>
  </el-card>
</template>

<script setup>
import { onMounted, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import http from '../api/http'

const profile = reactive({ username: '', realName: '', email: '', phone: '' })

onMounted(async () => {
  const { data } = await http.get('/api/profile/me')
  Object.assign(profile, data)
})

const save = async () => {
  await http.put('/api/profile/me', profile)
  ElMessage.success('更新成功')
}
</script>
