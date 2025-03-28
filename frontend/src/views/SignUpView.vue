<script setup>
  import { ref } from 'vue';
  const fullName = "";
  const email = "";
  const password = "";
  const confirmPassword = "";
  const showPassword = ref(false);

  function signUp() {
    if (password !== confirmPassword) {
      alert("Passwords do not match!");
    } else {
      alert("Sign-up successful!");
    }
  }
</script>

<template>
    <div class="signup-container">
      <div class="signup-card">
        <h2>Sign Up</h2>
        <form @submit.prevent="signUp">
          <div class="input-group">
            <input type="text" v-model="firstname" placeholder="First Name" required />
          </div>
          <div class="input-group">
            <input type="text" v-model="lastname" placeholder="Last Name" required />
          </div>
          <div class="input-group">
            <input type="email" v-model="username" placeholder="Email" required />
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
  import axios from '@/utils/axios';
  
  export default {
    data() {
      return {
        firstname: "",
        lastname: "",
        username: "",
        password: "",
        confirmPassword: "",
        showPassword: false,
      };
    },
    methods: {
      async signUp() {
        if (this.password !== this.confirmPassword) {
          alert("Passwords do not match!");
          return;
        }

        try {
          const response = await axios.post('/auth/register', {
            firstname: this.firstname,
            lastname: this.lastname,
            username: this.username, // email
            password: this.password,
            role: "CUSTOMER" // Default role for signup
          });

          if (response.status === 200) {
            this.$router.push('/login');
          }
        } catch (error) {
          const errorMessage = error.response?.data?.message || "An error occurred during registration";
          alert(errorMessage);
        }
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
    background: linear-gradient(to right, #3aa076, #3aa076);
  }
  
  /* Sign-Up Card */
  .signup-card {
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
  
  /* Sign Up Button */
  .signup-btn {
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
  
  .signup-btn:hover {
    background: #004d40;
  }
  
  /* Links */
  .login-link {
    margin-top: 10px;
    font-size: 0.9rem;
  }
  
  .login-link a {
    color: #00796b;
    text-decoration: none;
  }
  
  .login-link a:hover {
    text-decoration: underline;
  }
  </style>
  