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
      <!-- <p class="forgot-links">
        Forgot <a href="#">Username / Password?</a>
      </p> -->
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
  background: linear-gradient(to right, #3aa076, #00f2fe);
}

/* Login Card */
.login-card {
  background: white;
  padding: 2rem;
  border-radius: 10px;
  box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
  text-align: center;
  width: 350px;
}

/* Input Fields */
.input-group input {
  width: 100%;
  padding: 12px;
  margin: 10px 0;
  border: 1px solid #ccc;
  border-radius: 5px;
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
  background: #00796b;
  color: white;
  border: none;
  padding: 12px;
  width: 100%;
  font-size: 1rem;
  border-radius: 5px;
  cursor: pointer;
  transition: 0.3s;
}

.login-btn:hover {
  background: #004d40;
}

/* Links */
.forgot-links,
.signup-link {
  margin-top: 10px;
  font-size: 0.9rem;
}

.forgot-links a,
.signup-link a {
  color: #00796b;
  text-decoration: none;
}

.forgot-links a:hover,
.signup-link a:hover {
  text-decoration: underline;
}
</style>
