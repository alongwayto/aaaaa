<template>
  <el-container style="height: 100vh">
    <el-aside width="220px" v-if="$route.path !== '/login'">
      <el-menu :default-active="$route.path" router>
        <el-menu-item index="/">监控看板</el-menu-item>
        <el-menu-item index="/devices">设备管理</el-menu-item>
        <el-menu-item index="/faults">故障管理</el-menu-item>
        <el-menu-item index="/analytics">报表统计</el-menu-item>
        <el-menu-item index="/ai">AI助手</el-menu-item>
        <el-menu-item index="/profile">个人中心</el-menu-item>
        <el-menu-item index="/system">系统管理</el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header v-if="$route.path !== '/login'" style="display:flex;justify-content:space-between;align-items:center">
        <span>智能校园设备管理系统</span>
        <el-button type="danger" @click="logout">退出登录</el-button>
      </el-header>
      <el-main><router-view /></el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRouter } from 'vue-router'
const router = useRouter()
const logout = () => {
  localStorage.removeItem('token')
  router.push('/login')
}
</script>
