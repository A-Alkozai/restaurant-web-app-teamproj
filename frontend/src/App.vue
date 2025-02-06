<script setup>
import { RouterLink, RouterView } from 'vue-router'
</script>

<template>
  <h1>Restaurant app</h1>
  <nav>
    <RouterLink to="/">Home </RouterLink>
    <RouterLink to="/menu">Menu </RouterLink>
    <RouterLink to ="/cart">Cart </RouterLink>
  </nav>

  <RouterView />
</template>

<style scoped></style>
