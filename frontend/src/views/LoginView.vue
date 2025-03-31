<template>
  <div class="login-container">
    <div class="login-card">
      <h2>Login</h2>
      <form @submit.prevent="login">
        <div class="input-group">
          <input type="email" v-model="email" placeholder="Email" required />
        </div>
        <div class="input-group">
          <div class="password-label">
            <label>Password</label>
            <div class="tooltip-container">
              <span class="info-icon">i</span>
              <div class="tooltip">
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
          <input 
            :type="showPassword ? 'text' : 'password'" 
            v-model="password" 
            placeholder="Password" 
            required
            @input="checkPasswordStrength"
          />
          <div class="password-strength" v-if="password.length > 0">
            <div 
              class="strength-meter" 
              :class="strengthClass"
              :style="{ width: strengthPercentage + '%' }"
            ></div>
            <span class="strength-text">{{ strengthText }}</span>
          </div>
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
      rememberMe: false,
      strengthPercentage: 0,
      strengthText: "",
      strengthClass: ""
    };
  },
  created() {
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
    checkPasswordStrength() {
      let strength = 0;
      const length = this.password.length;
      
      strength += Math.min(50, (length * 5));
      
      if (length > 0) {
        if (/[A-Z]/.test(this.password)) strength += 10;
        if (/[0-9]/.test(this.password)) strength += 10;
        if (/[^A-Za-z0-9]/.test(this.password)) strength += 10;
        if (length > 8) strength += 20;
      }
      
      this.strengthPercentage = Math.min(100, strength);
      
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

/* Password Label */
.password-label {
  display: flex;
  align-items: center;
  gap: 5px;
}

/* Tooltip Styles */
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

.tooltip-container:hover .tooltip {
  visibility: visible;
  opacity: 1;
}

.tooltip ul {
  padding-left: 20px;
  margin: 8px 0 0 0;
}

.tooltip li {
  margin-bottom: 3px;
}

/* Password Strength Meter */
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

.strength-meter.weak {
  background: #ff4d4d;
}

.strength-meter.medium {
  background: #ffa500;
}

.strength-meter.strong {
  background: #3aa076;
}

.strength-text {
  display: block;
  font-size: 0.8rem;
  color: #666;
  text-align: right;
  margin-top: 3px;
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