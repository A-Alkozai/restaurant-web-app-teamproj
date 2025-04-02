import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import MenuView from '@/views/MenuView.vue'
import CartView from '@/views/CartView.vue'
import LoginView from '@/views/LoginView.vue'
import SignUpView from '@/views/SignUpView.vue' // Import SignUp Page
import AdminMenuView from '@/views/AdminMenuView.vue'
import TableManagement from '@/views/TableManagement.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView,
    },
    {
      path: '/menu',
      name: 'menu',
      component: MenuView
    },
    {
      path: '/cart',
      name: 'cart',
      component: CartView
    },
    {
      path: '/login',
      name: 'login',
      component: LoginView
    },
    {
      path: '/signup',
      name: 'signup',
      component: SignUpView // New Route for SignUp Page
    },
    {
      path: '/admin-menu',
      name: 'admin-menu',
      component: AdminMenuView
    },
    {
      path: '/table-management',
      name: 'table-management',
      component: TableManagement
    }
  ],
})

router.beforeEach((to, from, next) => {
  const publicPages = ['/login', '/signup', '/menu', '/cart', '/'];
  const authRequired = !publicPages.includes(to.path);
  const token = localStorage.getItem('accessToken');

  if (authRequired && !token) {
    next('/login');
  } else if ((to.path === '/login' || to.path === '/signup') && token) {
    next('/');
  } else {
    next();
  }
});

export default router
