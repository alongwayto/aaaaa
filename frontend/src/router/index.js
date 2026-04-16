import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '../views/LoginView.vue'
import DashboardView from '../views/DashboardView.vue'
import DeviceView from '../views/DeviceView.vue'
import FaultView from '../views/FaultView.vue'
import AnalyticsView from '../views/AnalyticsView.vue'
import SystemView from '../views/SystemView.vue'
import ProfileView from '../views/ProfileView.vue'
import AiView from '../views/AiView.vue'

const routes = [
  { path: '/login', component: LoginView },
  { path: '/', component: DashboardView },
  { path: '/devices', component: DeviceView },
  { path: '/faults', component: FaultView },
  { path: '/analytics', component: AnalyticsView },
  { path: '/system', component: SystemView },
  { path: '/profile', component: ProfileView },
  { path: '/ai', component: AiView }
]

const router = createRouter({ history: createWebHistory(), routes })
router.beforeEach((to, from, next) => {
  if (to.path !== '/login' && !localStorage.getItem('token')) return next('/login')
  next()
})

export default router
