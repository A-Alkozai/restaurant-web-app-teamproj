<template>
  <!-- Main login container with gradient background -->
  <div class="login-container">
    <!-- Centered card containing all login elements -->
    <div class="login-card">
      <h2>Login</h2>
      
      <!-- Form with submit prevention to handle manually -->
      <form @submit.prevent="login">
        <!-- Email input group -->
        <div class="input-group">
          <input 
            type="email" 
            v-model="email" 
            placeholder="Email" 
            required 
            aria-label="Email address"
          />
        </div>

        <!-- Password input group -->
        <div class="input-group">
          <label>Password</label>
          <input 
            :type="showPassword ? 'text' : 'password'" 
            v-model="password" 
            placeholder="Password" 
            required
            aria-label="Password"
          />
        </div>

        <!-- Show password toggle -->
        <div class="checkbox-group">
          <input 
            type="checkbox" 
            id="showPassword" 
            v-model="showPassword" 
            class="styled-checkbox"
            aria-label="Toggle password visibility"
          />
          <label for="showPassword">Show Password</label>
        </div>

        <!-- Remember me option -->
        <div class="checkbox-group">
          <input 
            type="checkbox" 
            id="rememberMe" 
            v-model="rememberMe" 
            class="styled-checkbox"
            aria-label="Remember my email"
          />
          <label for="rememberMe">Remember Me</label>
        </div>

        <!-- Submit button -->
        <button type="submit" class="login-btn" aria-label="Sign in">
          SIGN IN
        </button>
      </form>

      <!-- Sign up link for new users -->
      <p class="signup-link">
        Don't have an account? <router-link to="/signup">Sign up</router-link>
      </p>
    </div>
  </div>
</template>

<script>
import { useRouter } from "vue-router";
import axios from "@/utils/axios";

export default {
  setup() {
    const router = useRouter();
    return { router };
  },
  
  data() {
    return {
      email: "", // Stores user email input
      password: "", // Stores user password input
      showPassword: false, // Toggles password visibility
      rememberMe: false, // Controls 'Remember Me' functionality
    };
  },

  // Lifecycle hook - runs when component is created
  created() {
    // Check for remembered email in localStorage
    const rememberedEmail = localStorage.getItem('rememberedEmail');
    if (rememberedEmail) {
      this.email = rememberedEmail;
      this.rememberMe = true;
    }
  },

  methods: {
    /**
     * Handles login form submission
     * - Stores email in localStorage if 'Remember Me' is checked
     * - Authenticates with the server
     * - Stores tokens and redirects on success
     */
    async login() {
      // Handle remember me functionality
      if (this.rememberMe) {
        localStorage.setItem('rememberedEmail', this.email);
      } else {
        localStorage.removeItem('rememberedEmail');
      }
      
      // Authenticate with server
      try {
        const response = await axios.post(`/auth/authenticate`, {
          username: this.email,
          password: this.password,
        });
        
        if (response.status === 200) {
          localStorage.setItem("accessToken", response.data.access_token);
          localStorage.setItem("refreshToken", response.data.refresh_token);
          localStorage.setItem("userRole", response.data.userRole);
          this.router.push("/");
        }
      } catch (error) {
        console.log(error);
        const errorMessage = error.response?.data?.message || "Invalid credentials";
        alert(errorMessage);
      }
    },
  }
};
</script>

<style scoped>
/* Background styling with gradient */
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(to right, #3aa076, #00f2fe);
}

/* Card styling */
.login-card {
  background: white;
  padding: 2rem;
  border-radius: 10px;
  box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
  text-align: center;
  width: 350px;
}

/* Input field styling */
.input-group {
  margin-bottom: 5px;
}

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

.input-group label {
  display: block;
  text-align: left;
  margin-bottom: 5px;
}

/* Checkbox styling */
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

/* Login button styling */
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

/* Sign up link styling */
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

/* Mobile responsiveness */
@media (max-width: 480px) {
  .login-card {
    width: 90%;
    padding: 1.5rem;
  }
}
</style>