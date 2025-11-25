import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import registerUser from '@/views/registerUser.vue'
import registerWriter from '@/views/registerWriter.vue'

const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView,
  },
  {
    path: "/registerUser",
    name: "registerUser",
    component: registerUser,
  },
  {
    path: "/registerWriter",
    name: "registerWriter",
    component: registerWriter,
  },

]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router