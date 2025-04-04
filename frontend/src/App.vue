<script setup>
import { RouterLink, RouterView } from "vue-router";
import { ref, onMounted, watch } from "vue";
import { useRouter } from "vue-router";
import "@/assets/base.css";

const router = useRouter();
const isLoggedIn = ref(false);
const userRole = ref(null);

const checkAuthStatus = () => {
  isLoggedIn.value = !!localStorage.getItem("accessToken");
  userRole.value = localStorage.getItem("userRole");
};

const logout = () => {
  localStorage.removeItem("accessToken");
  localStorage.removeItem("refreshToken");
  localStorage.removeItem("userRole");
  isLoggedIn.value = false;
  userRole.value = null;
  router.push("/");
};

onMounted(() => {
  checkAuthStatus();
});

// Check auth status whenever the route changes
watch(
  () => router.currentRoute.value,
  () => {
    checkAuthStatus();
  }
);
</script>

<template>
  <div class="container">
    <header class="header">
      <h1 class="logo">OAXACA</h1>
      <nav class="nav">
        <RouterLink to="/" class="nav-link">Home</RouterLink>
        <RouterLink to="/menu" class="nav-link">Menu</RouterLink>
        <RouterLink to="/cart" class="nav-link">Cart</RouterLink>
        <template v-if="isLoggedIn">
          <RouterLink v-if="userRole === 'CUSTOMER'" to="/my-orders" class="nav-link">My Orders</RouterLink>
          <RouterLink v-if="userRole === 'STAFF'" to="/staff-page" class="nav-link">Staff Page</RouterLink>
          <RouterLink v-if="userRole === 'STAFF'" to="/table-management" class="nav-link">Tables</RouterLink>
          <button @click="logout" class="nav-link logout-btn">Logout</button>
        </template>
        <template v-else>
          <RouterLink to="/login" class="nav-link">Login</RouterLink>
          <RouterLink to="/signup" class="nav-link">Sign Up</RouterLink>
        </template>
      </nav>
    </header>

    <main class="main-content">
      <RouterView />
    </main>
  </div>
</template>

<style scoped>
.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 1rem;
}

.header {
  background-color: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1rem 0;
  border-bottom: 2px solid var(--light);
  margin-bottom: 2rem;
  position: sticky;
  top: 0;
  z-index: 3;
}

.logo {
  font-size: 2rem;
  color: var(--secondary);
}

.nav {
  display: flex;
  gap: 1.5rem;
}

.nav-link {
  text-decoration: none;
  color: var(--primary);
  font-weight: 500;
  padding: 0.5rem;
  border-radius: var(--border-radius);
}

.nav-link:hover {
  background-color: var(--secondary);
  color: black;
}

.nav-link.router-link-active {
  background-color: var(--secondary);
  color: white;
}

.logout-btn {
  background: none;
  background-color: rgb(239, 14, 14);
  box-shadow: 2px 2px 2px black;
  color: black;
  border: none;
  cursor: pointer;
  font-size: inherit;
  font-family: inherit;
}

.logout-btn:hover {
  background-color: rgb(194, 15, 15);
}

.main-content {
  min-height: 70vh;
  padding: 2rem 0;
}
</style>
