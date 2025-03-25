<!-- src/views/LoginView.vue -->
<script setup>
import { ref } from 'vue';

const loginSubmitted = ref(false);
const formData = ref({
  username: '',
  password: ''
});

const handleLogin = () => {
  loginSubmitted.value = true;
};
</script>

<template>
  <div class="login-container">
    <h1>Login</h1>
    <form @submit.prevent="handleLogin">
      <div>
        <label for="username">Username</label>
        <input
          type="text"
          id="username"
          v-model="formData.username"
        >
      </div>
      <div>
        <label for="password">Password</label>
        <input
          type="password"
          id="password"
          v-model="formData.password"
        >
      </div>
      <button type="submit">Login</button>
    </form>
    <p v-if="loginSubmitted">Login Submitted</p>
  </div>
</template>

<style scoped>
.login-container {
  max-width: 400px;
  margin: 0 auto;
  padding: 20px;
}
</style>