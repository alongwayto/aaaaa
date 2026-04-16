<template>
  <el-card>
    <el-form>
      <el-form-item label="问题">
        <el-input v-model="question" type="textarea" :rows="3" />
      </el-form-item>
      <el-button type="primary" @click="ask">获取建议</el-button>
    </el-form>
    <el-alert v-if="answer" :title="answer" type="success" style="margin-top:16px" />
  </el-card>
</template>

<script setup>
import { ref } from 'vue'
import http from '../api/http'

const question = ref('如何降低设备故障风险？')
const answer = ref('')
const ask = async () => {
  const { data } = await http.post('/api/ai/assistant', { question: question.value })
  answer.value = data.answer
}
</script>
