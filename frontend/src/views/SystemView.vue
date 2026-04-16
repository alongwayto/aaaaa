<template>
  <el-card>
    <el-space>
      <el-button type="primary" @click="backup">数据备份</el-button>
      <el-input v-model="restoreFile" placeholder="输入备份文件名" style="width:260px" />
      <el-button type="warning" @click="restore">数据恢复</el-button>
    </el-space>
  </el-card>
  <el-card style="margin-top:16px" header="操作日志">
    <el-table :data="logs">
      <el-table-column prop="username" label="用户" />
      <el-table-column prop="action" label="动作" />
      <el-table-column prop="target" label="目标" />
      <el-table-column prop="createdAt" label="时间" />
    </el-table>
  </el-card>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import http from '../api/http'

const logs = ref([])
const restoreFile = ref('')
const load = async () => {
  logs.value = (await http.get('/api/system/logs')).data
}
onMounted(load)
const backup = async () => {
  const { data } = await http.post('/api/system/backup')
  ElMessage.success(`备份完成：${data.file}`)
}
const restore = async () => {
  await http.post('/api/system/restore', null, { params: { fileName: restoreFile.value } })
  ElMessage.success('恢复成功')
}
</script>
