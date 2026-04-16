<template>
  <el-card>
    <template #header><el-button type="primary" @click="visible=true">上报故障</el-button></template>
    <el-table :data="list">
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="deviceId" label="设备ID" />
      <el-table-column prop="title" label="故障" />
      <el-table-column prop="status" label="状态" />
      <el-table-column prop="updatedAt" label="更新时间" />
    </el-table>
  </el-card>
  <el-dialog v-model="visible" title="故障上报">
    <el-form :model="form">
      <el-form-item label="设备ID"><el-input v-model.number="form.deviceId" /></el-form-item>
      <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
      <el-form-item label="描述"><el-input v-model="form.description" type="textarea" /></el-form-item>
    </el-form>
    <template #footer><el-button type="primary" @click="submit">提交</el-button></template>
  </el-dialog>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import http from '../api/http'

const list = ref([])
const visible = ref(false)
const form = reactive({ deviceId: 1, title: '', description: '' })
const load = async () => {
  const { data } = await http.get('/api/faults')
  list.value = data
}
onMounted(load)
const submit = async () => {
  await http.post('/api/faults', form)
  visible.value = false
  load()
}
</script>
