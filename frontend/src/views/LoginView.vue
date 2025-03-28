<script setup>
import { ref } from 'vue';
const email = "";
const password = ""
const showPassword = ref(false);
function login() {
  alert("Login Submitted!");
}
</script>

<template>
  <div class="login-container">
    <div class="login-card">
      <h2>Login</h2>
      <form @submit.prevent="login">
        <div class="input-group">
          <input type="email" v-model="username" placeholder="Email" required />
        </div>
        <div class="input-group">
          <input :type="showPassword ? 'text' : 'password'" v-model="password" placeholder="Password" required />
        </div>
        <div class="checkbox-group">
          <input type="checkbox" id="showPassword" v-model="showPassword" />
          <label for="showPassword">Show Password</label>
        </div>
        <button type="submit" class="login-btn">SIGN IN</button>
      </form>
      <p class="signup-link">
        Don't have an account? <router-link to="/signup">Sign up</router-link>
      </p>
    </div>
  </div>
</template>

<script>
import axios from '@/utils/axios';

export default {
  data() {
    return {
      username: "",
      password: "",
      showPassword: false,
    };
  },
  methods: {
    async login() {
      try {
        const response = await axios.post('/auth/authenticate', {
          username: this.username,
          password: this.password
        });


        if (response.status === 200) {
          localStorage.setItem('accessToken', response.data.access_token);
          localStorage.setItem('refreshToken', response.data.refresh_token);
          localStorage.setItem('userRole', response.data.userRole);

          // Redirect to cart page
          this.$router.push('/cart');
        }
      } catch (error) {
        const errorMessage = error.response?.data?.message || "Invalid credentials";
        alert(errorMessage);
      }
    },
  },
};
</script>

<style scoped>
/* Background */
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(to right, var(--secondary), var(--secondary-hover));
}

/* Login Card */
.login-card {
  background: white;
  padding: 2rem;
  border-radius: var(--border-radius);
  box-shadow: var(--shadow);
  text-align: center;
  width: 350px;
}

/* Input Fields */
.input-group input {
  width: 100%;
  padding: 12px;
  margin: 10px 0;
  border: 1px solid #ccc;
  border-radius: var(--border-radius);
  font-size: 1rem;
  outline: none;
}

/* Checkbox */
.checkbox-group {
  display: flex;
  align-items: center;
  gap: 5px;
  font-size: 0.9rem;
  margin: 10px 0;
}

/* Sign In Button */
.login-btn {
  background: var(--secondary);
  color: white;
  border: none;
  padding: 12px;
  width: 100%;
  font-size: 1rem;
  border-radius: var(--border-radius);
  cursor: pointer;
  transition: 0.3s;
}

.login-btn:hover {
  background: var(--secondary-hover);
}

/* Links */
.signup-link {
  margin-top: 10px;
  font-size: 0.9rem;
}

.signup-link a {
  color: var(--secondary);
  text-decoration: none;
}

.signup-link a:hover {
  text-decoration: underline;
}
</style>
