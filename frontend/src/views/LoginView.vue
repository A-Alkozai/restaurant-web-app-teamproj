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

        <!-- Password input group with additional features -->
        <div class="input-group">
          <!-- Password label with info tooltip -->
          <div class="password-label">
            <label>Password</label>
            <div class="tooltip-container">
              <!-- Info icon that triggers tooltip on hover -->
              <span class="info-icon" aria-label="Password requirements">i</span>
              <!-- Tooltip with password requirements -->
              <div class="tooltip" role="tooltip">
                Password must contain:
                <ul>
                  <li>At least 8 characters</li>
                  <li>1 uppercase letter</li>
                  <li>1 number</li>
                  <li>1 special character</li>
                </ul>
              </div>
            </div>
          </div>

          <!-- Password input with dynamic type (text/password) -->
          <input 
            :type="showPassword ? 'text' : 'password'" 
            v-model="password" 
            placeholder="Password" 
            required
            @input="checkPasswordStrength"
            aria-label="Password"
          />

          <!-- Visual password strength indicator -->
          <div class="password-strength" v-if="password.length > 0">
            <div 
              class="strength-meter" 
              :class="strengthClass"
              :style="{ width: strengthPercentage + '%' }"
              aria-hidden="true"
            ></div>
            <span class="strength-text">{{ strengthText }}</span>
          </div>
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
      strengthPercentage: 0, // Password strength score (0-100)
      strengthText: "", // Text description of strength
      strengthClass: "" // CSS class for strength meter color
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

    /**
     * Calculates password strength based on complexity
     * - Length contributes 50% of score (max 50 points)
     * - Complexity contributes remaining 50%:
     *   - Uppercase letters (+10)
     *   - Numbers (+10)
     *   - Special chars (+10)
     *   - Length > 8 chars (+20)
     * - Updates visual strength meter in real-time
     */
    checkPasswordStrength() {
      let strength = 0;
      const length = this.password.length;
      
      // Length contributes up to 50% of total score
      strength += Math.min(50, (length * 5));
      
      // Complexity contributes remaining 50%
      if (length > 0) {
        if (/[A-Z]/.test(this.password)) strength += 10; // Uppercase
        if (/[0-9]/.test(this.password)) strength += 10; // Numbers
        if (/[^A-Za-z0-9]/.test(this.password)) strength += 10; // Special chars
        if (length > 8) strength += 20; // Bonus for longer passwords
      }
      
      // Ensure score doesn't exceed 100%
      this.strengthPercentage = Math.min(100, strength);
      
      // Set strength level text and color class
      if (strength < 40) {
        this.strengthText = "Weak";
        this.strengthClass = "weak";
      } else if (strength < 70) {
        this.strengthText = "Medium";
        this.strengthClass = "medium";
      } else {
        this.strengthText = "Strong";
        this.strengthClass = "strong";
      }
    }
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

/* Password label with tooltip */
.password-label {
  display: flex;
  align-items: center;
  gap: 5px;
}

/* Tooltip styling */
.tooltip-container {
  position: relative;
  display: inline-block;
}

.info-icon {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 16px;
  height: 16px;
  background: #00796b;
  color: white;
  border-radius: 50%;
  font-size: 0.7rem;
  font-weight: bold;
  cursor: help;
}

.tooltip {
  visibility: hidden;
  width: 200px;
  background-color: #333;
  color: #fff;
  text-align: left;
  border-radius: 6px;
  padding: 10px;
  position: absolute;
  z-index: 1;
  bottom: 125%;
  left: 50%;
  transform: translateX(-50%);
  opacity: 0;
  transition: opacity 0.3s;
  font-size: 0.8rem;
}

/* Tooltip arrow */
.tooltip::after {
  content: "";
  position: absolute;
  top: 100%;
  left: 50%;
  margin-left: -5px;
  border-width: 5px;
  border-style: solid;
  border-color: #333 transparent transparent transparent;
}

/* Show tooltip on hover */
.tooltip-container:hover .tooltip {
  visibility: visible;
  opacity: 1;
}

/* Password strength meter */
.password-strength {
  margin-top: -5px;
  margin-bottom: 10px;
  height: 5px;
  background: #f0f0f0;
  border-radius: 3px;
  overflow: hidden;
  position: relative;
}

.strength-meter {
  height: 100%;
  transition: width 0.3s ease, background 0.3s ease;
}

/* Strength level colors */
.strength-meter.weak {
  background: #ff4d4d; /* Red for weak */
}

.strength-meter.medium {
  background: #ffa500; /* Orange for medium */
}

.strength-meter.strong {
  background: #3aa076; /* Green for strong */
}

.strength-text {
  display: block;
  font-size: 0.8rem;
  color: #666;
  text-align: right;
  margin-top: 3px;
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
  
  .tooltip {
    width: 180px;
    left: 30px;
    transform: none;
  }
}
</style>