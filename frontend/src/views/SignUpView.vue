<template>
    <div class="signup-container">
      <div class="signup-card">
        <h2>Sign Up</h2>
        <form @submit.prevent="signUp">
          <div class="input-group">
            <input type="text" v-model="fullName" placeholder="Full Name" required />
          </div>
          <div class="input-group">
            <input type="email" v-model="email" placeholder="Email" required />
          </div>
          <div class="input-group">
            <input :type="showPassword ? 'text' : 'password'" v-model="password" placeholder="Password" required />
          </div>
          <div class="input-group">
            <input :type="showPassword ? 'text' : 'password'" v-model="confirmPassword" placeholder="Confirm Password" required />
          </div>
          <div class="checkbox-group">
            <input type="checkbox" id="showPassword" v-model="showPassword" />
            <label for="showPassword">Show Password</label>
          </div>
          <button type="submit" class="signup-btn">SIGN UP</button>
        </form>
        <p class="login-link">
          Already have an account? <router-link to="/login">Login</router-link>
        </p>
      </div>
    </div>
  </template>
  
  <script>
  export default {
    data() {
      return {
        fullName: "",
        email: "",
        password: "",
        confirmPassword: "",
        showPassword: false,
      };
    },
    methods: {
      signUp() {
        if (this.password !== this.confirmPassword) {
          alert("Passwords do not match!");
          return;
        }
        alert("Sign-up successful!");
      },
    },
  };
  </script>
  
  <style scoped>
  /* Background */
  .signup-container {
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    background: linear-gradient(to right, var(--secondary), var(--secondary-hover));
  }
  
  /* Sign-Up Card */
  .signup-card {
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
  
  /* Sign Up Button */
  .signup-btn {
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
  
  .signup-btn:hover {
    background: var(--secondary-hover);
  }
  
  /* Links */
  .login-link {
    margin-top: 10px;
    font-size: 0.9rem;
  }
  
  .login-link a {
    color: var(--secondary);
    text-decoration: none;
  }
  
  .login-link a:hover {
    text-decoration: underline;
  }
  </style>
  