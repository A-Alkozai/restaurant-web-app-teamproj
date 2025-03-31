<script setup>
import { ref } from "vue";
import { useRouter } from "vue-router";
import axios from "axios";
let firstname = "";
let lastname = "";
let email = "";
let password = "";
let confirmPassword = "";
let showPassword = ref(false);
const apiUrl = "http://localhost:2800/api";
const router = useRouter();

const signUp = async () => {
  if (password !== confirmPassword) {
    alert("Passwords do not match!");
    return;
  }
  try {
    const response = await axios.post(apiUrl + "/auth/register", {
      firstname: firstname,
      lastname: lastname,
      username: email,
      password: password,
      role: "CUSTOMER", // Default role for signup
    });
    if (response.status === 200) {
      alert("Account Registered Successfully.");
      router.push("/login");
    }
  } catch (error) {
    console.log(error);
    const errorMessage =
      error.response?.data?.message || "An error occurred during registration";
    alert(errorMessage);
  }
};
</script>

<template>
  <div class="signup-container">
    <div class="signup-card">
      <h2>Sign Up</h2>
      <form @submit.prevent="signUp">
        <div class="input-group">
          <input
            type="text"
            v-model="firstname"
            placeholder="First Name"
            required
          />
        </div>
        <div class="input-group">
          <input
            type="text"
            v-model="lastname"
            placeholder="Last Name"
            required
          />
        </div>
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
        <div class="input-group">
          <input
            :type="showPassword ? 'text' : 'password'"
            v-model="confirmPassword"
            placeholder="Confirm Password"
            required
          />
        </div>
        <div class="password-info">
          <p>Password must be at least 8 characters and must contain:</p>
          <ul>
            <li>At least 1 uppercase character</li>
            <li>At least 1 numerical character (0 to 9)</li>
            <li>At least 1 special character</li>
          </ul>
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

<style scoped>
/* Background */
.signup-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(
    to right,
    var(--secondary),
    var(--secondary-hover)
  );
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

.password-info {
  text-align: left;
}
</style>
