<template>
  <el-row :gutter="16">
    <el-col :span="6"><el-card>设备总数：{{ data.total }}</el-card></el-col>
    <el-col :span="6"><el-card>在线设备：{{ data.online }}</el-card></el-col>
    <el-col :span="6"><el-card>告警设备：{{ data.alert }}</el-card></el-col>
    <el-col :span="6"><el-card>离线设备：{{ data.offline }}</el-card></el-col>
  </el-row>
  <div ref="trendRef" style="height:380px;margin-top:16px"></div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import * as echarts from 'echarts'
import http from '../api/http'

const data = ref({ total: 0, online: 0, alert: 0, offline: 0 })
const trendRef = ref(null)

onMounted(async () => {
  const overview = await http.get('/api/monitor/overview')
  data.value = overview.data
  const trend = await http.get('/api/monitor/trend')
  const chart = echarts.init(trendRef.value)
  chart.setOption({
    title: { text: '设备状态趋势' },
    xAxis: { type: 'category', data: trend.data.map((i) => i.collectedAt) },
    yAxis: { type: 'value' },
    series: [{ data: trend.data.map((i) => i.loadPercent), type: 'line', smooth: true }]
  })
})
</script>
