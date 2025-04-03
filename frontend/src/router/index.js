import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import MenuView from '@/views/MenuView.vue'
import CartView from '@/views/CartView.vue'
import LoginView from '@/views/LoginView.vue'
import TableManagement from '@/views/TableManagement.vue'
import SignUpView from '@/views/SignUpView.vue'
import MyOrdersView from '@/views/MyOrdersView.vue'
import StaffView from '@/views/StaffView.vue'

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
      component: SignUpView
    },
    {
      path: '/table-management',
      name: 'table-management',
      component: TableManagement
    },
    {
      path: '/my-orders',
      name: 'myOrders',
      component: MyOrdersView
    },
    {
      path: '/staff-page',
      name: 'staff-page',
      component: StaffView
    }
  ],
})

router.beforeEach((to, from, next) => {
  const publicPages = ['/login', '/signup', '/menu', '/cart', '/'];
  const authRequired = !publicPages.includes(to.path);
  const token = localStorage.getItem('accessToken');

  if (authRequired && !token) {
    alert("You must be logged in to access this page.")
    next('/login');
  } else if ((to.path === '/login' || to.path === '/signup') && token) {
    next('/');
  } else {
    next();
  }
});

export default router
