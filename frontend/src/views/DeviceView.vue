<template>
  <el-card>
    <template #header>
      <el-button type="primary" @click="open">新增设备</el-button>
      <el-button @click="download">导出CSV</el-button>
    </template>
    <el-table :data="list" style="width:100%">
      <el-table-column prop="code" label="编码" />
      <el-table-column prop="name" label="名称" />
      <el-table-column prop="category" label="分类" />
      <el-table-column prop="location" label="位置" />
      <el-table-column prop="status" label="状态" />
    </el-table>
  </el-card>
  <el-dialog v-model="visible" title="新增设备">
    <el-form :model="form">
      <el-form-item label="编码"><el-input v-model="form.code" /></el-form-item>
      <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
      <el-form-item label="分类"><el-input v-model="form.category" /></el-form-item>
      <el-form-item label="位置"><el-input v-model="form.location" /></el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="visible=false">取消</el-button>
      <el-button type="primary" @click="submit">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import http from '../api/http'

const list = ref([])
const visible = ref(false)
const form = reactive({ code: '', name: '', category: '', location: '' })
const load = async () => {
  const { data } = await http.get('/api/devices')
  list.value = data
}
onMounted(load)
const open = () => (visible.value = true)
const submit = async () => {
  await http.post('/api/devices', form)
  visible.value = false
  load()
}
const download = () => {
  window.open((import.meta.env.VITE_API_BASE || 'http://localhost:8080') + '/api/devices/export')
}
</script>
