<template>
  <el-row :gutter="16">
    <el-col :span="8"><el-card>设备使用率：{{ (usage.usageRate * 100).toFixed(2) }}%</el-card></el-col>
    <el-col :span="8"><el-card>维护总成本：¥{{ cost.totalCost || 0 }}</el-card></el-col>
  </el-row>
  <div ref="pieRef" style="height:380px;margin-top:16px"></div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import http from '../api/http'

const usage = ref({ usageRate: 0 })
const cost = ref({ totalCost: 0 })
const pieRef = ref(null)

onMounted(async () => {
  usage.value = (await http.get('/api/analytics/usage-rate')).data
  cost.value = (await http.get('/api/analytics/maintenance-cost')).data
  const frequency = (await http.get('/api/analytics/fault-frequency')).data
  const chart = echarts.init(pieRef.value)
  chart.setOption({
    title: { text: '故障类型统计', left: 'center' },
    tooltip: { trigger: 'item' },
    series: [{ type: 'pie', data: Object.keys(frequency).map((k) => ({ name: k, value: frequency[k] })) }]
  })
})
</script>
