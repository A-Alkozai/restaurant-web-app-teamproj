<script setup>
import { ref } from 'vue';

let loginSubmitted = ref(false)

const handleLogin = () => {
    loginSubmitted.value = true
}
</script>

<template>
  <h1>Login</h1>
  <label for="username">Username</label>
  <input type="text" id="username" name="username">
  <br>
  <label for="password">Password</label>
  <input type="text" id="password" name="password">
  <br>
  <button @click="handleLogin">Login</button>
  <p v-if="loginSubmitted">Login Submitted</p>
</template>

<style scoped></style>