<template>
  <div class="login-container">
    <div class="login-card">
      <h2>Login</h2>
      <form @submit.prevent="login">
        <div class="input-group">
          <input type="email" v-model="email" placeholder="Email" required />
        </div>
        <div class="input-group">
          <input 
            :type="showPassword ? 'text' : 'password'" 
            v-model="password" 
            placeholder="Password" 
            required 
          />
        </div>
        <div class="checkbox-group">
          <input 
            type="checkbox" 
            id="showPassword" 
            v-model="showPassword" 
            class="styled-checkbox"
          />
          <label for="showPassword">Show Password</label>
        </div>
        <div class="checkbox-group">
          <input 
            type="checkbox" 
            id="rememberMe" 
            v-model="rememberMe" 
            class="styled-checkbox"
          />
          <label for="rememberMe">Remember Me</label>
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
export default {
  data() {
    return {
      email: "",
      password: "",
      showPassword: false,
      rememberMe: false
    };
  },
  created() {
    // Load remembered email if exists
    const rememberedEmail = localStorage.getItem('rememberedEmail');
    if (rememberedEmail) {
      this.email = rememberedEmail;
      this.rememberMe = true;
    }
  },
  methods: {
    login() {
      if (this.rememberMe) {
        localStorage.setItem('rememberedEmail', this.email);
      } else {
        localStorage.removeItem('rememberedEmail');
      }
      alert("Login submitted!");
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
  transition: border-color 0.3s;
}

.input-group input:focus {
  border-color: #00796b;
}

/* Checkbox Groups */
.checkbox-group {
  display: flex;
  align-items: center;
  margin: 8px 0;
  font-size: 0.9rem;
}

.styled-checkbox {
  width: 16px;
  height: 16px;
  margin-right: 8px;
  accent-color: #00796b;
  cursor: pointer;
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
  transition: background 0.3s;
  margin-top: 10px;
}

.login-btn:hover {
  background: #004d40;
}

/* Links */
.signup-link {
  margin-top: 15px;
  font-size: 0.9rem;
  color: #555;
}

.signup-link a {
  color: #00796b;
  text-decoration: none;
  transition: color 0.3s;
}

.signup-link a:hover {
  color: #004d40;
  text-decoration: underline;
}
</style>