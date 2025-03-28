<script setup>
import { RouterLink, RouterView } from 'vue-router'
import '@/assets/base.css'
</script>

<template>
  <div class="container">
    <header class="header">
      <h1 class="logo">OAXACA</h1>
      <nav class="nav">
        <RouterLink to="/" class="nav-link">Home</RouterLink>
        <RouterLink to="/menu" class="nav-link">Menu</RouterLink>
        <RouterLink to="/cart" class="nav-link">Cart</RouterLink>
        <RouterLink to="/login" class="nav-link">Login</RouterLink>
        <RouterLink to="/signup" class="nav-link">Sign Up</RouterLink>
        <RouterLink to="/admin-menu" class="nav-link">Admin Menu</RouterLink>
      </nav>
    </header>
    
    <main class="main-content">
      <RouterView />
    </main>
  </div>
</template>

<style scoped>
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

.nav-link.router-link-active {
  background-color: var(--secondary);
  color: white;
}

.main-content {
  min-height: 70vh;
  padding: 2rem 0;
}
</style>